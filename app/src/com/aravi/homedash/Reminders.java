package com.aravi.homedash;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Task reminders. The page hands over the full list of upcoming reminders whenever data
 * changes; we keep a copy (so they survive a reboot) and schedule one alarm per task.
 */
public class Reminders extends BroadcastReceiver {
    static final String CHANNEL = "reminders_v2";   // new id: channel settings can't be changed once created
    private static final String PREFS = "reminders";

    /** Replace all scheduled reminders with this list: [{id, at (epoch ms), title}]. */
    static void setAll(Context c, String json) {
        SharedPreferences p = c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        cancel(c, p.getString("list", "[]"));
        p.edit().putString("list", json).apply();
        schedule(c, json);
    }

    /** After a reboot alarms are gone; schedule the saved ones again. */
    static void reschedule(Context c) {
        schedule(c, c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString("list", "[]"));
    }

    private static void schedule(Context c, String json) {
        AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
        long now = System.currentTimeMillis();
        try {
            JSONArray a = new JSONArray(json);
            for (int i = 0; i < a.length(); i++) {
                JSONObject r = a.getJSONObject(i);
                long at = r.getLong("at");
                if (at <= now) continue;
                PendingIntent pi = pending(c, r.getInt("id"), r.optString("title", "Task"));
                if (Build.VERSION.SDK_INT >= 23) am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi);
                else am.setExact(AlarmManager.RTC_WAKEUP, at, pi);
            }
        } catch (Exception ignored) { }
    }

    private static void cancel(Context c, String json) {
        AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
        try {
            JSONArray a = new JSONArray(json);
            for (int i = 0; i < a.length(); i++) {
                JSONObject r = a.getJSONObject(i);
                am.cancel(pending(c, r.getInt("id"), r.optString("title", "Task")));
            }
        } catch (Exception ignored) { }
    }

    private static PendingIntent pending(Context c, int id, String title) {
        Intent i = new Intent(c, Reminders.class).putExtra("id", id).putExtra("title", title);
        return PendingIntent.getBroadcast(c, id, i, PendingIntent.FLAG_UPDATE_CURRENT);
    }

    /** An alarm fired: show the notification. */
    @Override
    public void onReceive(Context c, Intent intent) {
        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())
                || "android.intent.action.QUICKBOOT_POWERON".equals(intent.getAction())) {
            reschedule(c);
            return;
        }
        NotificationManager nm = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= 26 && nm.getNotificationChannel(CHANNEL) == null) {
            // The sound is played below on the alarm stream (MIUI often mutes sideloaded apps'
            // notification sounds), so the channel itself is silent but vibrates and pops up.
            NotificationChannel ch = new NotificationChannel(CHANNEL, "Task reminders", NotificationManager.IMPORTANCE_HIGH);
            ch.setDescription("Reminders for to-do tasks and vehicle documents");
            ch.setSound(null, null);
            ch.enableVibration(true);
            ch.setVibrationPattern(new long[]{0, 400, 200, 400});
            nm.createNotificationChannel(ch);
            if (nm.getNotificationChannel("reminders") != null) nm.deleteNotificationChannel("reminders");   // old, possibly muted channel
        }
        playSound(c);
        Intent open = new Intent(c, DashboardActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        PendingIntent tap = PendingIntent.getActivity(c, 0, open, PendingIntent.FLAG_UPDATE_CURRENT);
        Notification.Builder b = Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(c, CHANNEL) : new Notification.Builder(c);
        b.setSmallIcon(android.R.drawable.ic_popup_reminder)
                .setContentTitle(intent.getStringExtra("title"))
                .setContentText("To-do reminder")
                .setContentIntent(tap)
                .setAutoCancel(true)
                .setCategory(Notification.CATEGORY_REMINDER);
        if (Build.VERSION.SDK_INT < 26) b.setPriority(Notification.PRIORITY_HIGH).setDefaults(Notification.DEFAULT_VIBRATE);
        nm.notify(intent.getIntExtra("id", 0), b.build());
    }

    /** Plays the phone's notification tone on the alarm stream (alarm volume), stopping after 6 s. */
    private void playSound(Context c) {
        try {
            android.net.Uri uri = android.media.RingtoneManager.getDefaultUri(android.media.RingtoneManager.TYPE_NOTIFICATION);
            if (uri == null) uri = android.media.RingtoneManager.getDefaultUri(android.media.RingtoneManager.TYPE_ALARM);
            final android.media.Ringtone tone = android.media.RingtoneManager.getRingtone(c.getApplicationContext(), uri);
            if (tone == null) return;
            if (Build.VERSION.SDK_INT >= 21) tone.setAudioAttributes(new android.media.AudioAttributes.Builder()
                    .setUsage(android.media.AudioAttributes.USAGE_ALARM)
                    .setContentType(android.media.AudioAttributes.CONTENT_TYPE_SONIFICATION).build());
            final PendingResult pr = goAsync();   // keep the receiver alive while the tone plays
            tone.play();
            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(() -> {
                try { tone.stop(); } catch (Exception ignored) { }
                pr.finish();
            }, 6000);
        } catch (Exception ignored) { }
    }

    /** Settings → Test reminder: fires a sample reminder in 5 seconds. */
    static void test(Context c) {
        AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
        PendingIntent pi = pending(c, 999999, "Test reminder: this is how Aravi's Daybook reminders sound");
        long at = System.currentTimeMillis() + 5000;
        if (Build.VERSION.SDK_INT >= 23) am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi);
        else am.setExact(AlarmManager.RTC_WAKEUP, at, pi);
    }
}
