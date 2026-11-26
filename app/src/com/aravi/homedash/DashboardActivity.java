package com.aravi.homedash;

import android.annotation.SuppressLint;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Collections;
import java.util.List;

/**
 * HomeDash home screen: a WebView showing assets/index.html (the dashboard, to-do, Poy,
 * Travel essentials, Trip planner and apps). All data lives in the page's localStorage.
 * The "Android" JavaScript interface gives the page the few things only Android can do.
 */
public class DashboardActivity extends Activity {

    private WebView web;
    private volatile String appsJson;

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applySystemBarColors();

        web = new WebView(this);
        web.setBackgroundColor(isDark() ? Color.parseColor("#16130b") : Color.parseColor("#fff8f2"));
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);          // all data is kept in localStorage
        s.setAllowFileAccess(true);
        s.setAllowContentAccess(false);
        s.setMediaPlaybackRequiresUserGesture(true);
        s.setTextZoom(100);                    // keep the layout as designed
        web.setOverScrollMode(View.OVER_SCROLL_NEVER);
        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return !url.startsWith("file:///android_asset/");   // stay inside the app
            }
        });
        web.setWebChromeClient(new WebChromeClient() {
            // The ✨ mic asks for audio: grant it to our own page once Android's mic permission is given.
            @Override
            public void onPermissionRequest(final android.webkit.PermissionRequest request) {
                runOnUiThread(() -> {
                    boolean wantsAudio = false;
                    for (String r : request.getResources())
                        if (android.webkit.PermissionRequest.RESOURCE_AUDIO_CAPTURE.equals(r)) wantsAudio = true;
                    if (!wantsAudio || !String.valueOf(request.getOrigin()).startsWith("file:")) { request.deny(); return; }
                    if (checkSelfPermission(android.Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
                        request.grant(new String[]{android.webkit.PermissionRequest.RESOURCE_AUDIO_CAPTURE});
                    } else {
                        pendingMic = request;
                        requestPermissions(new String[]{android.Manifest.permission.RECORD_AUDIO}, REQ_MIC);
                    }
                });
            }
        });
        web.addJavascriptInterface(new Bridge(), "Android");
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");

        // Build the app list in the background so the drawer opens instantly.
        new Thread(() -> appsJson = buildApps(), "apps-list").start();
    }

    @Override
    public void onBackPressed() {
        // The page decides: close a text box, go up one screen, or stay on the home screen.
        web.evaluateJavascript("window.homedashBack && window.homedashBack()", null);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (web != null) web.onResume();
    }

    @Override
    protected void onPause() {
        if (web != null) web.onPause();
        super.onPause();
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        // Pressing Home while already here: return to the dashboard screen.
        if (web != null) web.evaluateJavascript("window.homedashHome && window.homedashHome()", null);
    }

    @Override
    public void onConfigurationChanged(Configuration c) {
        super.onConfigurationChanged(c);
        applySystemBarColors();
    }

    /** Set by the page when the in-app theme is Light or Dark (null = follow the phone). */
    private Boolean darkOverride = null;

    private boolean isDark() {
        if (darkOverride != null) return darkOverride;
        return (getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK)
                == Configuration.UI_MODE_NIGHT_YES;
    }

    /** Status / navigation bar colours matching the page's light or dark surface. */
    private void applySystemBarColors() {
        int bg = isDark() ? Color.parseColor("#16130b") : Color.parseColor("#fff8f2");
        getWindow().setStatusBarColor(bg);
        getWindow().setNavigationBarColor(bg);
        View decor = getWindow().getDecorView();
        int flags = decor.getSystemUiVisibility();
        if (isDark()) {
            flags &= ~View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
            if (Build.VERSION.SDK_INT >= 26) flags &= ~View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
        } else {
            flags |= View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
            if (Build.VERSION.SDK_INT >= 26) flags |= View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
        }
        decor.setSystemUiVisibility(flags);
    }

    // ------------------------------------------------------------------ app list

    private String buildApps() {
        try {
            PackageManager pm = getPackageManager();
            Intent i = new Intent(Intent.ACTION_MAIN);
            i.addCategory(Intent.CATEGORY_LAUNCHER);
            List<ResolveInfo> list = pm.queryIntentActivities(i, 0);
            Collections.sort(list, (a, b) -> a.loadLabel(pm).toString().compareToIgnoreCase(b.loadLabel(pm).toString()));
            JSONArray out = new JSONArray();
            for (ResolveInfo r : list) {
                if (getPackageName().equals(r.activityInfo.packageName)) continue;
                JSONObject o = new JSONObject();
                o.put("label", r.loadLabel(pm).toString());
                o.put("pkg", r.activityInfo.packageName);
                o.put("activity", r.activityInfo.name);
                o.put("icon", iconDataUrl(r.loadIcon(pm)));
                out.put(o);
            }
            return out.toString();
        } catch (Exception e) {
            return "[]";
        }
    }

    private static String iconDataUrl(Drawable d) {
        int size = 96;
        Bitmap bmp = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(bmp);
        d.setBounds(0, 0, size, size);
        d.draw(c);
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        bmp.compress(Bitmap.CompressFormat.PNG, 100, b);
        bmp.recycle();
        return "data:image/png;base64," + Base64.encodeToString(b.toByteArray(), Base64.NO_WRAP);
    }

    // ------------------------------------------------------------------ old native data

    /** Tasks and Poy items saved by the earlier native HomeDash (SQLite), for a one-time import. */
    private String readLegacyData() {
        File f = getDatabasePath("tasks.db");
        if (!f.exists()) return "null";
        try (SQLiteDatabase db = SQLiteDatabase.openDatabase(f.getPath(), null, SQLiteDatabase.OPEN_READONLY)) {
            JSONObject out = new JSONObject();
            JSONArray tasks = new JSONArray();
            try (Cursor c = db.rawQuery("SELECT title, due, done, created FROM tasks", null)) {
                while (c.moveToNext()) {
                    tasks.put(new JSONObject().put("title", c.getString(0)).put("due", c.getString(1))
                            .put("done", c.getInt(2) == 1).put("created", c.getLong(3)));
                }
            } catch (Exception ignored) { }
            JSONArray items = new JSONArray();
            try (Cursor c = db.rawQuery("SELECT list, title, checked, created FROM checklist", null)) {
                while (c.moveToNext()) {
                    items.put(new JSONObject().put("list", c.getString(0)).put("title", c.getString(1))
                            .put("checked", c.getInt(2) == 1).put("created", c.getLong(3)));
                }
            } catch (Exception ignored) { }   // older version had no checklist table
            out.put("tasks", tasks);
            out.put("items", items);
            return out.toString();
        } catch (Exception e) {
            return "null";
        }
    }

    // ------------------------------------------------------------------ bridge

    private class Bridge {
        @JavascriptInterface
        public String apps() {
            String j = appsJson;
            if (j == null) { j = buildApps(); appsJson = j; }
            return j;
        }

        @JavascriptInterface
        public void launch(String pkg, String activity) {
            runOnUiThread(() -> {
                try {
                    Intent i;
                    if (activity != null && !activity.isEmpty()) {
                        i = new Intent(Intent.ACTION_MAIN);
                        i.addCategory(Intent.CATEGORY_LAUNCHER);
                        i.setClassName(pkg, activity);
                    } else {
                        i = getPackageManager().getLaunchIntentForPackage(pkg);
                    }
                    if (i == null) return;
                    i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED);
                    startActivity(i);
                } catch (Exception ignored) { }
            });
        }

        @JavascriptInterface
        public void setKeepScreenOn(boolean on) {
            runOnUiThread(() -> {
                if (on) getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                else getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
            });
        }

        @JavascriptInterface
        public String legacyData() {
            return readLegacyData();
        }

        /** Apps installed or removed: rebuild the list next time the drawer opens. */
        @JavascriptInterface
        public void refreshApps() {
            new Thread(() -> appsJson = buildApps(), "apps-list").start();
        }

        // ---------------------------------------------------------- backups
        /** Writes a backup file; returns its path, or "ERROR: reason". Keeps the newest 14. */
        @JavascriptInterface
        public String writeBackup(String name, String json) {
            try {
                File dir = backupDir();
                if (!dir.exists() && !dir.mkdirs()) return "ERROR: can't create " + dir;
                File f = new File(dir, new File(name).getName());
                try (FileOutputStream o = new FileOutputStream(f)) { o.write(json.getBytes(StandardCharsets.UTF_8)); }
                File[] all = dir.listFiles((d, n) -> n.startsWith("homedash-") && n.endsWith(".json"));
                if (all != null && all.length > 14) {
                    Arrays.sort(all, (a, b) -> Long.compare(b.lastModified(), a.lastModified()));
                    for (int i = 14; i < all.length; i++) all[i].delete();
                }
                return f.getPath();
            } catch (Exception e) {
                return "ERROR: " + e.getMessage();
            }
        }

        /** [{name, size, modified}] newest first, from both backup folders. */
        @JavascriptInterface
        public String listBackups() {
            JSONArray out = new JSONArray();
            try {
                java.util.List<File> files = new java.util.ArrayList<>();
                for (File dir : new File[]{publicBackupDir(), privateBackupDir()}) {
                    File[] fs = dir == null ? null : dir.listFiles((d, n) -> n.startsWith("homedash-") && n.endsWith(".json"));
                    if (fs != null) files.addAll(Arrays.asList(fs));
                }
                Collections.sort(files, (a, b) -> Long.compare(b.lastModified(), a.lastModified()));
                java.util.Set<String> seen = new java.util.HashSet<>();
                for (File f : files) {
                    if (!seen.add(f.getName())) continue;
                    out.put(new JSONObject().put("name", f.getName()).put("size", f.length()).put("modified", f.lastModified()));
                }
            } catch (Exception ignored) { }
            return out.toString();
        }

        @JavascriptInterface
        public String readBackup(String name) {
            for (File dir : new File[]{publicBackupDir(), privateBackupDir()}) {
                File f = dir == null ? null : new File(dir, new File(name).getName());
                if (f != null && f.isFile()) {
                    try (FileInputStream in = new FileInputStream(f)) {
                        ByteArrayOutputStream b = new ByteArrayOutputStream();
                        byte[] buf = new byte[8192];
                        int n;
                        while ((n = in.read(buf)) > 0) b.write(buf, 0, n);
                        return new String(b.toByteArray(), StandardCharsets.UTF_8);
                    } catch (Exception ignored) { }
                }
            }
            return "";
        }

        // ---------------------------------------------------------- reminders, share, theme
        @JavascriptInterface
        public void setReminders(String json) {
            Reminders.setAll(DashboardActivity.this, json);
        }

        @JavascriptInterface
        public void share(String text) {
            runOnUiThread(() -> {
                Intent send = new Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, text);
                startActivity(Intent.createChooser(send, "Share"));
            });
        }

        /** Opens Android's "save as" picker; the page hears back via homedashExported(ok). */
        @JavascriptInterface
        public void exportBackup(String name, String json) {
            runOnUiThread(() -> startExport(name, json));
        }

        /** Opens Android's file picker; the chosen file's text goes to homedashRestore(text). */
        @JavascriptInterface
        public void importBackup() {
            runOnUiThread(DashboardActivity.this::startImport);
        }

        @JavascriptInterface
        public void setDarkBars(boolean dark) {
            runOnUiThread(() -> { darkOverride = dark; applySystemBarColors(); });
        }

        /**
         * HTTPS request for AI and cloud sync, done natively (no browser CORS limits). Runs in the
         * background; the result goes to window.homedashHttp(id, status, text). status 0 = no
         * connection or refused. Only the services HomeDash uses are allowed.
         */
        @JavascriptInterface
        public void httpRequest(String id, String method, String url, String headersJson, String body) {
            new Thread(() -> {
                int status = 0;
                String text;
                java.net.HttpURLConnection c = null;
                try {
                    java.net.URL u = new java.net.URL(url);
                    if (!"https".equals(u.getProtocol()) || !ALLOWED_HOSTS.contains(u.getHost()))
                        throw new SecurityException("Host not allowed: " + u.getHost());
                    c = (java.net.HttpURLConnection) u.openConnection();
                    c.setConnectTimeout(20000);
                    c.setReadTimeout(120000);
                    c.setRequestMethod("POST".equals(method) ? "POST" : "GET");
                    JSONObject h = new JSONObject(headersJson == null || headersJson.isEmpty() ? "{}" : headersJson);
                    boolean b64 = "1".equals(h.optString("x-hd-body-base64"));   // binary body (audio upload) sent as base64
                    h.remove("x-hd-body-base64");
                    for (java.util.Iterator<String> it = h.keys(); it.hasNext(); ) { String k = it.next(); c.setRequestProperty(k, h.getString(k)); }
                    if ("POST".equals(method) && body != null) {
                        c.setDoOutput(true);
                        byte[] bytes = b64 ? Base64.decode(body, Base64.DEFAULT) : body.getBytes(StandardCharsets.UTF_8);
                        try (OutputStream o = c.getOutputStream()) { o.write(bytes); }
                    }
                    status = c.getResponseCode();
                    InputStream in = status >= 400 ? c.getErrorStream() : c.getInputStream();
                    ByteArrayOutputStream b = new ByteArrayOutputStream();
                    if (in != null) try (InputStream r = in) { byte[] buf = new byte[8192]; int n; while ((n = r.read(buf)) > 0) b.write(buf, 0, n); }
                    text = new String(b.toByteArray(), StandardCharsets.UTF_8);
                } catch (Exception e) {
                    status = 0;
                    text = String.valueOf(e.getMessage());
                } finally {
                    if (c != null) c.disconnect();
                }
                final String js = "window.homedashHttp && window.homedashHttp(" + JSONObject.quote(id) + "," + status + "," + JSONObject.quote(text) + ")";
                web.post(() -> web.evaluateJavascript(js, null));
            }, "http").start();
        }
    }

    private static final java.util.Set<String> ALLOWED_HOSTS = new java.util.HashSet<>(Arrays.asList(
            "api.anthropic.com", "api.openai.com", "generativelanguage.googleapis.com", "openrouter.ai",
            "kuwuqcctqcldbwblbnfs.supabase.co"));

    // ------------------------------------------------------------------ backup folders
    // Automatic daily backups go to the app's own folder (no storage permission needed).
    // To keep a copy that survives an uninstall, "Save a copy" uses Android's file picker
    // (Documents, Downloads, Google Drive...), and "Restore from a file" reads one back.

    private File publicBackupDir() { return null; }

    private File privateBackupDir() { return getExternalFilesDir("backups"); }

    private File backupDir() { return privateBackupDir(); }

    private static final int REQ_EXPORT = 11, REQ_IMPORT = 12, REQ_MIC = 13;
    private android.webkit.PermissionRequest pendingMic;

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] results) {
        super.onRequestPermissionsResult(requestCode, permissions, results);
        if (requestCode != REQ_MIC || pendingMic == null) return;
        if (results.length > 0 && results[0] == PackageManager.PERMISSION_GRANTED)
            pendingMic.grant(new String[]{android.webkit.PermissionRequest.RESOURCE_AUDIO_CAPTURE});
        else pendingMic.deny();
        pendingMic = null;
    }
    private String pendingExport;

    void startExport(String name, String json) {
        pendingExport = json;
        Intent i = new Intent(Intent.ACTION_CREATE_DOCUMENT)
                .addCategory(Intent.CATEGORY_OPENABLE)
                .setType("application/json")
                .putExtra(Intent.EXTRA_TITLE, name);
        startActivityForResult(i, REQ_EXPORT);
    }

    void startImport() {
        Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT)
                .addCategory(Intent.CATEGORY_OPENABLE)
                .setType("*/*")
                .putExtra(Intent.EXTRA_MIME_TYPES, new String[]{"application/json", "text/plain", "application/octet-stream"});
        startActivityForResult(i, REQ_IMPORT);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != RESULT_OK || data == null || data.getData() == null) {
            if (requestCode == REQ_EXPORT) pendingExport = null;
            return;
        }
        if (requestCode == REQ_EXPORT && pendingExport != null) {
            boolean ok;
            try (OutputStream o = getContentResolver().openOutputStream(data.getData(), "wt")) {
                o.write(pendingExport.getBytes(StandardCharsets.UTF_8));
                ok = true;
            } catch (Exception e) {
                ok = false;
            }
            pendingExport = null;
            web.evaluateJavascript("window.homedashExported && window.homedashExported(" + ok + ")", null);
        } else if (requestCode == REQ_IMPORT) {
            try (InputStream in = getContentResolver().openInputStream(data.getData())) {
                ByteArrayOutputStream b = new ByteArrayOutputStream();
                byte[] buf = new byte[8192];
                int n;
                while ((n = in.read(buf)) > 0) b.write(buf, 0, n);
                String text = new String(b.toByteArray(), StandardCharsets.UTF_8);
                web.evaluateJavascript("window.homedashRestore && window.homedashRestore(" + JSONObject.quote(text) + ")", null);
            } catch (Exception e) {
                web.evaluateJavascript("window.homedashRestore && window.homedashRestore('')", null);
            }
        }
    }
}
