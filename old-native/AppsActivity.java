package com.aravi.homedash;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/** App drawer: every launchable app, with search. Needed because this replaces the home screen. */
public class AppsActivity extends Activity {

    static class App {
        String label;
        String pkg;
        String activity;
        Drawable icon;
    }

    private final List<App> all = new ArrayList<>();
    private final List<App> shown = new ArrayList<>();
    private BaseAdapter adapter;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(Ui.BG);
        getWindow().setNavigationBarColor(Ui.BG);
        int pad = Ui.dp(this, 16);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Ui.BG);
        root.setPadding(pad, pad, pad, 0);

        EditText search = new EditText(this);
        search.setHint("Search apps");
        search.setSingleLine(true);
        search.setTextColor(Ui.TEXT);
        search.setHintTextColor(Ui.DIM);
        search.setBackground(Ui.round(Ui.CARD, Ui.dp(this, 14)));
        search.setPadding(Ui.dp(this, 16), Ui.dp(this, 12), Ui.dp(this, 16), Ui.dp(this, 12));
        root.addView(search, new LinearLayout.LayoutParams(-1, -2));

        GridView grid = new GridView(this);
        grid.setNumColumns(4);
        grid.setVerticalSpacing(Ui.dp(this, 10));
        grid.setPadding(0, Ui.dp(this, 14), 0, Ui.dp(this, 14));
        grid.setClipToPadding(false);
        adapter = new BaseAdapter() {
            @Override public int getCount() { return shown.size(); }
            @Override public Object getItem(int i) { return shown.get(i); }
            @Override public long getItemId(int i) { return i; }
            @Override public View getView(int i, View convert, ViewGroup parent) {
                LinearLayout cell = (LinearLayout) convert;
                if (cell == null) {
                    cell = new LinearLayout(AppsActivity.this);
                    cell.setOrientation(LinearLayout.VERTICAL);
                    cell.setGravity(Gravity.CENTER_HORIZONTAL);
                    cell.setPadding(0, Ui.dp(AppsActivity.this, 6), 0, Ui.dp(AppsActivity.this, 6));
                    ImageView img = new ImageView(AppsActivity.this);
                    int s = Ui.dp(AppsActivity.this, 52);
                    cell.addView(img, new LinearLayout.LayoutParams(s, s));
                    TextView t = Ui.text(AppsActivity.this, "", 12, Ui.TEXT, false);
                    t.setGravity(Gravity.CENTER);
                    t.setMaxLines(2);
                    t.setPadding(Ui.dp(AppsActivity.this, 2), Ui.dp(AppsActivity.this, 6), Ui.dp(AppsActivity.this, 2), 0);
                    cell.addView(t);
                }
                App a = shown.get(i);
                ((ImageView) cell.getChildAt(0)).setImageDrawable(a.icon);
                ((TextView) cell.getChildAt(1)).setText(a.label);
                return cell;
            }
        };
        grid.setAdapter(adapter);
        grid.setOnItemClickListener((p, v, i, id) -> {
            App a = shown.get(i);
            Intent launch = new Intent(Intent.ACTION_MAIN);
            launch.addCategory(Intent.CATEGORY_LAUNCHER);
            launch.setClassName(a.pkg, a.activity);
            launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED);
            startActivity(launch);
        });
        root.addView(grid, new LinearLayout.LayoutParams(-1, 0, 1));

        search.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) { }
            @Override public void onTextChanged(CharSequence s, int a, int b, int c) { filter(s.toString()); }
            @Override public void afterTextChanged(Editable s) { }
        });
        setContentView(root);
        loadApps();
    }

    private void loadApps() {
        PackageManager pm = getPackageManager();
        Intent i = new Intent(Intent.ACTION_MAIN);
        i.addCategory(Intent.CATEGORY_LAUNCHER);
        all.clear();
        for (ResolveInfo r : pm.queryIntentActivities(i, 0)) {
            if (getPackageName().equals(r.activityInfo.packageName)) continue;
            App a = new App();
            a.label = r.loadLabel(pm).toString();
            a.pkg = r.activityInfo.packageName;
            a.activity = r.activityInfo.name;
            a.icon = r.loadIcon(pm);
            all.add(a);
        }
        Collections.sort(all, (x, y) -> x.label.compareToIgnoreCase(y.label));
        filter("");
    }

    private void filter(String q) {
        String s = q.trim().toLowerCase(Locale.getDefault());
        shown.clear();
        for (App a : all) if (s.isEmpty() || a.label.toLowerCase(Locale.getDefault()).contains(s)) shown.add(a);
        adapter.notifyDataSetChanged();
    }
}
