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
    static final String CHANNEL = "reminders";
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
            NotificationChannel ch = new NotificationChannel(CHANNEL, "Task reminders", NotificationManager.IMPORTANCE_HIGH);
            ch.setDescription("Reminders for to-do tasks");
            nm.createNotificationChannel(ch);
        }
        Intent open = new Intent(c, DashboardActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        PendingIntent tap = PendingIntent.getActivity(c, 0, open, PendingIntent.FLAG_UPDATE_CURRENT);
        Notification.Builder b = Build.VERSION.SDK_INT >= 26 ? new Notification.Builder(c, CHANNEL) : new Notification.Builder(c);
        b.setSmallIcon(android.R.drawable.ic_popup_reminder)
                .setContentTitle(intent.getStringExtra("title"))
                .setContentText("To-do reminder")
                .setContentIntent(tap)
                .setAutoCancel(true)
                .setCategory(Notification.CATEGORY_REMINDER);
        if (Build.VERSION.SDK_INT < 26) b.setPriority(Notification.PRIORITY_HIGH).setDefaults(Notification.DEFAULT_ALL);
        nm.notify(intent.getIntExtra("id", 0), b.build());
    }
}
