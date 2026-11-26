package com.aravi.homedash;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/** Home screen: greeting, date and today's tasks, with quick links to the to-do list and apps. */
public class DashboardActivity extends Activity {

    private LinearLayout todayList;
    private TextView greeting, dateLine, todayCount;
    private String shownDay = "";

    private final BroadcastReceiver clock = new BroadcastReceiver() {
        @Override public void onReceive(Context c, Intent i) {
            if (!TaskDb.today().equals(shownDay)) refresh();   // a new day started
        }
    };

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(Ui.BG);
        getWindow().setNavigationBarColor(Ui.BG);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Ui.BG);

        ScrollView scroll = new ScrollView(this);
        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        int pad = Ui.dp(this, 20);
        content.setPadding(pad, Ui.dp(this, 28), pad, pad);
        scroll.addView(content);

        greeting = Ui.text(this, "", 16, Ui.DIM, false);
        content.addView(greeting);
        dateLine = Ui.text(this, "", 34, Ui.TEXT, true);
        dateLine.setPadding(0, Ui.dp(this, 2), 0, Ui.dp(this, 22));
        content.addView(dateLine);

        // Today card
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackground(Ui.round(Ui.CARD, Ui.dp(this, 20)));
        card.setPadding(Ui.dp(this, 18), Ui.dp(this, 16), Ui.dp(this, 18), Ui.dp(this, 10));

        LinearLayout head = new LinearLayout(this);
        head.setGravity(Gravity.CENTER_VERTICAL);
        TextView title = Ui.text(this, "Today", 20, Ui.TEXT, true);
        head.addView(title, new LinearLayout.LayoutParams(0, -2, 1));
        todayCount = Ui.text(this, "", 14, Ui.DIM, false);
        head.addView(todayCount);
        card.addView(head);

        todayList = new LinearLayout(this);
        todayList.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams tl = new LinearLayout.LayoutParams(-1, -2);
        tl.topMargin = Ui.dp(this, 6);
        card.addView(todayList, tl);
        content.addView(card);

        // Actions
        LinearLayout actions = new LinearLayout(this);
        actions.setOrientation(LinearLayout.HORIZONTAL);
        TextView add = Ui.button(this, "＋  Add task", Ui.ACCENT, Ui.BG);
        add.setOnClickListener(v -> Ui.addTask(this, this::refresh));
        TextView list = Ui.button(this, "To-do list", Ui.LINE, Ui.TEXT);
        list.setOnClickListener(v -> startActivity(new Intent(this, TodoActivity.class)));
        LinearLayout.LayoutParams a1 = new LinearLayout.LayoutParams(0, -2, 1);
        LinearLayout.LayoutParams a2 = new LinearLayout.LayoutParams(0, -2, 1);
        a2.leftMargin = Ui.dp(this, 12);
        actions.addView(add, a1);
        actions.addView(list, a2);
        LinearLayout.LayoutParams alp = new LinearLayout.LayoutParams(-1, -2);
        alp.topMargin = Ui.dp(this, 16);
        content.addView(actions, alp);

        TextView poy = Ui.button(this, "Poy checklists", Ui.LINE, Ui.TEXT);
        poy.setOnClickListener(v -> startActivity(new Intent(this, PoyActivity.class)));
        LinearLayout.LayoutParams plp = new LinearLayout.LayoutParams(-1, -2);
        plp.topMargin = Ui.dp(this, 12);
        content.addView(poy, plp);

        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        // Apps (the home screen still needs a way to every app)
        TextView apps = Ui.button(this, "⠿  Apps", Ui.CARD, Ui.TEXT);
        apps.setOnClickListener(v -> startActivity(new Intent(this, AppsActivity.class)));
        LinearLayout.LayoutParams ap = new LinearLayout.LayoutParams(-1, -2);
        ap.setMargins(pad, 0, pad, Ui.dp(this, 16));
        root.addView(apps, ap);

        setContentView(root);
    }

    @Override
    protected void onResume() {
        super.onResume();
        registerReceiver(clock, new IntentFilter(Intent.ACTION_TIME_TICK));
        refresh();
    }

    @Override
    protected void onPause() {
        super.onPause();
        try { unregisterReceiver(clock); } catch (Exception ignored) { }
    }

    @Override
    public void onBackPressed() {
        // This is the home screen; Back stays here.
    }

    private void refresh() {
        shownDay = TaskDb.today();
        int h = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
        greeting.setText(h < 12 ? "Good morning" : h < 17 ? "Good afternoon" : "Good evening");
        dateLine.setText(new SimpleDateFormat("EEEE, d MMMM", Locale.getDefault()).format(new Date()));

        List<TaskDb.Task> tasks = TaskDb.get(this).forDay(shownDay);
        todayList.removeAllViews();
        int done = 0;
        for (TaskDb.Task t : tasks) if (t.done) done++;
        todayCount.setText(tasks.isEmpty() ? "" : done + " of " + tasks.size() + " done");

        if (tasks.isEmpty()) {
            TextView empty = Ui.text(this, "Nothing planned for today. Tap “Add task” to add one.", 15, Ui.DIM, false);
            empty.setPadding(0, Ui.dp(this, 10), 0, Ui.dp(this, 12));
            todayList.addView(empty);
            return;
        }
        for (int i = 0; i < tasks.size(); i++) {
            if (i > 0) {
                View sep = new View(this);
                sep.setBackgroundColor(Ui.LINE);
                todayList.addView(sep, new LinearLayout.LayoutParams(-1, 1));
            }
            todayList.addView(Ui.taskRow(this, tasks.get(i), false, this::refresh));
        }
    }
}
