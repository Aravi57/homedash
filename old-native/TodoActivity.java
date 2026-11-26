package com.aravi.homedash;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** The full to-do list: overdue, today, upcoming days, then finished tasks. */
public class TodoActivity extends Activity {

    private LinearLayout list;
    private boolean showDone;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(Ui.BG);
        getWindow().setNavigationBarColor(Ui.BG);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Ui.BG);
        int pad = Ui.dp(this, 20);

        LinearLayout bar = new LinearLayout(this);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setPadding(Ui.dp(this, 8), Ui.dp(this, 14), pad, Ui.dp(this, 8));
        TextView back = Ui.text(this, "←", 26, Ui.TEXT, false);
        back.setPadding(Ui.dp(this, 12), 0, Ui.dp(this, 12), 0);
        back.setOnClickListener(v -> finish());
        bar.addView(back);
        bar.addView(Ui.text(this, "To-do", 26, Ui.TEXT, true), new LinearLayout.LayoutParams(0, -2, 1));
        TextView add = Ui.button(this, "＋  Add", Ui.ACCENT, Ui.BG);
        add.setOnClickListener(v -> Ui.addTask(this, this::refresh));
        bar.addView(add);
        root.addView(bar);

        TextView hint = Ui.text(this, "Tap a task to tick it off · press and hold to edit or delete", 13, Ui.DIM, false);
        hint.setPadding(pad, 0, pad, Ui.dp(this, 8));
        root.addView(hint);

        ScrollView scroll = new ScrollView(this);
        list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);
        list.setPadding(pad, 0, pad, pad);
        scroll.addView(list);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));
        setContentView(root);
    }

    @Override
    protected void onResume() {
        super.onResume();
        refresh();
    }

    private void refresh() {
        list.removeAllViews();
        String today = TaskDb.today();
        List<TaskDb.Task> overdue = new ArrayList<>(), done = new ArrayList<>();
        Map<String, List<TaskDb.Task>> byDay = new LinkedHashMap<>();
        for (TaskDb.Task t : TaskDb.get(this).all()) {
            if (t.done) done.add(t);
            else if (t.due.compareTo(today) < 0) overdue.add(t);
            else {
                List<TaskDb.Task> l = byDay.get(t.due);
                if (l == null) byDay.put(t.due, l = new ArrayList<>());
                l.add(t);
            }
        }

        if (overdue.isEmpty() && byDay.isEmpty() && done.isEmpty()) {
            TextView empty = Ui.text(this, "No tasks yet. Tap “Add” to create your first one.", 16, Ui.DIM, false);
            empty.setPadding(0, Ui.dp(this, 24), 0, 0);
            list.addView(empty);
            return;
        }
        if (!overdue.isEmpty()) section("Overdue", overdue, true, Ui.DANGER);
        if (!byDay.containsKey(today)) {
            sectionTitle("Today", Ui.ACCENT);
            TextView none = Ui.text(this, "Nothing for today", 15, Ui.DIM, false);
            none.setPadding(0, Ui.dp(this, 4), 0, Ui.dp(this, 8));
            list.addView(none);
        }
        for (Map.Entry<String, List<TaskDb.Task>> e : byDay.entrySet()) {
            boolean isToday = e.getKey().equals(today);
            section(TaskDb.friendly(e.getKey()), e.getValue(), false, isToday ? Ui.ACCENT : Ui.TEXT);
        }
        if (!done.isEmpty()) {
            TextView toggle = Ui.button(this, (showDone ? "Hide" : "Show") + " finished (" + done.size() + ")", Ui.CARD, Ui.DIM);
            toggle.setOnClickListener(v -> { showDone = !showDone; refresh(); });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
            lp.topMargin = Ui.dp(this, 18);
            list.addView(toggle, lp);
            if (showDone) for (TaskDb.Task t : done) list.addView(Ui.taskRow(this, t, true, this::refresh));
        }
    }

    private void section(String title, List<TaskDb.Task> tasks, boolean showDates, int color) {
        sectionTitle(title, color);
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackground(Ui.round(Ui.CARD, Ui.dp(this, 16)));
        card.setPadding(Ui.dp(this, 14), Ui.dp(this, 2), Ui.dp(this, 14), Ui.dp(this, 2));
        for (int i = 0; i < tasks.size(); i++) {
            if (i > 0) {
                View sep = new View(this);
                sep.setBackgroundColor(Ui.LINE);
                card.addView(sep, new LinearLayout.LayoutParams(-1, 1));
            }
            card.addView(Ui.taskRow(this, tasks.get(i), showDates, this::refresh));
        }
        list.addView(card);
    }

    private void sectionTitle(String s, int color) {
        TextView t = Ui.text(this, s, 15, color, true);
        t.setPadding(Ui.dp(this, 4), Ui.dp(this, 18), 0, Ui.dp(this, 8));
        list.addView(t);
    }
}
