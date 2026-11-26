package com.aravi.homedash;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.InputType;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.Calendar;

/** Shared look (colors, text, buttons) and the add / edit task dialog. */
final class Ui {
    static final int BG = Color.parseColor("#101214");
    static final int CARD = Color.parseColor("#1A1D21");
    static final int LINE = Color.parseColor("#2A2E34");
    static final int TEXT = Color.parseColor("#EEF0F2");
    static final int DIM = Color.parseColor("#9AA1AA");
    static final int ACCENT = Color.parseColor("#F2B84B");   // warm amber
    static final int DONE = Color.parseColor("#5C636C");
    static final int DANGER = Color.parseColor("#E5625E");

    private Ui() { }

    static int dp(Context c, float v) {
        return (int) (v * c.getResources().getDisplayMetrics().density + 0.5f);
    }

    static TextView text(Context c, String s, float sp, int color, boolean bold) {
        TextView v = new TextView(c);
        v.setText(s);
        v.setTextSize(TypedValue.COMPLEX_UNIT_SP, sp);
        v.setTextColor(color);
        if (bold) v.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
        return v;
    }

    static GradientDrawable round(int color, float radiusPx) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(color);
        g.setCornerRadius(radiusPx);
        return g;
    }

    static TextView button(Context c, String label, int bg, int fg) {
        TextView b = text(c, label, 16, fg, true);
        b.setGravity(Gravity.CENTER);
        b.setPadding(dp(c, 18), dp(c, 14), dp(c, 18), dp(c, 14));
        b.setBackground(round(bg, dp(c, 14)));
        b.setClickable(true);
        b.setFocusable(true);
        return b;
    }

    /** One task row: round checkbox + title (+ optional date line). */
    static View taskRow(Context c, TaskDb.Task t, boolean showDate, Runnable onChanged) {
        LinearLayout row = new LinearLayout(c);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(c, 4), dp(c, 12), dp(c, 4), dp(c, 12));

        TextView box = text(c, t.done ? "✓" : "", 15, BG, true);
        box.setGravity(Gravity.CENTER);
        GradientDrawable ring = new GradientDrawable();
        ring.setShape(GradientDrawable.OVAL);
        if (t.done) ring.setColor(ACCENT); else ring.setStroke(dp(c, 2), DIM);
        box.setBackground(ring);
        row.addView(box, new LinearLayout.LayoutParams(dp(c, 26), dp(c, 26)));

        LinearLayout col = new LinearLayout(c);
        col.setOrientation(LinearLayout.VERTICAL);
        TextView title = text(c, t.title, 17, t.done ? DONE : TEXT, false);
        if (t.done) title.setPaintFlags(title.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        col.addView(title);
        if (showDate) {
            boolean overdue = !t.done && t.due.compareTo(TaskDb.today()) < 0;
            col.addView(text(c, TaskDb.friendly(t.due) + (overdue ? " · overdue" : ""), 13,
                    overdue ? DANGER : DIM, false));
        }
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, -2, 1);
        lp.leftMargin = dp(c, 14);
        row.addView(col, lp);

        View.OnClickListener toggle = v -> {
            TaskDb.get(c).setDone(t.id, !t.done);
            onChanged.run();
        };
        box.setOnClickListener(toggle);
        row.setOnClickListener(toggle);
        row.setOnLongClickListener(v -> {
            if (c instanceof Activity) editTask((Activity) c, t, onChanged);
            return true;
        });
        return row;
    }

    // ------------------------------------------------------------- dialogs

    static void addTask(Activity a, Runnable onSaved) {
        taskDialog(a, null, onSaved);
    }

    static void editTask(Activity a, TaskDb.Task t, Runnable onSaved) {
        taskDialog(a, t, onSaved);
    }

    private static void taskDialog(Activity a, TaskDb.Task existing, Runnable onSaved) {
        final Calendar due = existing == null ? Calendar.getInstance() : TaskDb.parse(existing.due);

        LinearLayout box = new LinearLayout(a);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(a, 22), dp(a, 8), dp(a, 22), 0);

        EditText title = new EditText(a);
        title.setHint("What needs doing?");
        title.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_SENTENCES);
        title.setImeOptions(EditorInfo.IME_ACTION_DONE);
        title.setTextColor(TEXT);
        title.setHintTextColor(DIM);
        if (existing != null) {
            title.setText(existing.title);
            title.setSelection(existing.title.length());
        }
        box.addView(title);

        TextView date = button(a, "📅  " + TaskDb.friendly(TaskDb.format(due)), LINE, TEXT);
        LinearLayout.LayoutParams dlp = new LinearLayout.LayoutParams(-1, -2);
        dlp.topMargin = dp(a, 12);
        box.addView(date, dlp);
        date.setOnClickListener(v -> new DatePickerDialog(a, (picker, y, m, d) -> {
            due.set(y, m, d);
            date.setText("📅  " + TaskDb.friendly(TaskDb.format(due)));
        }, due.get(Calendar.YEAR), due.get(Calendar.MONTH), due.get(Calendar.DAY_OF_MONTH)).show());

        AlertDialog.Builder b = new AlertDialog.Builder(a, android.R.style.Theme_DeviceDefault_Dialog_Alert)
                .setTitle(existing == null ? "New task" : "Edit task")
                .setView(box)
                .setPositiveButton("Save", null)
                .setNegativeButton("Cancel", null);
        if (existing != null) {
            b.setNeutralButton("Delete", (d, w) -> confirmDelete(a, existing, onSaved));
        }
        AlertDialog dlg = b.create();
        dlg.setOnShowListener(d -> dlg.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String s = title.getText().toString().trim();
            if (s.isEmpty()) {
                title.setError("Type a task first");
                return;
            }
            if (existing == null) TaskDb.get(a).add(s, TaskDb.format(due));
            else TaskDb.get(a).update(existing.id, s, TaskDb.format(due));
            dlg.dismiss();
            onSaved.run();
        }));
        if (dlg.getWindow() != null) {
            dlg.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE);
        }
        dlg.show();
        title.requestFocus();
    }

    private static void confirmDelete(Activity a, TaskDb.Task t, Runnable onDone) {
        new AlertDialog.Builder(a, android.R.style.Theme_DeviceDefault_Dialog_Alert)
                .setTitle("Delete task?")
                .setMessage("“" + t.title + "” will be removed. This can't be undone.")
                .setPositiveButton("Delete", (d, w) -> {
                    TaskDb.get(a).delete(t.id);
                    onDone.run();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
