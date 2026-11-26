package com.aravi.homedash;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.List;

/** Two reusable checklists, "To Poy" and "From Poy". Items stay; tick them off and reset with Uncheck all. */
public class PoyActivity extends Activity {

    private static final String[][] LISTS = {{"to", "To Poy"}, {"from", "From Poy"}};
    private LinearLayout content;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(Ui.BG);
        getWindow().setNavigationBarColor(Ui.BG);
        int pad = Ui.dp(this, 20);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Ui.BG);

        LinearLayout bar = new LinearLayout(this);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setPadding(Ui.dp(this, 8), Ui.dp(this, 14), pad, Ui.dp(this, 4));
        TextView back = Ui.text(this, "←", 26, Ui.TEXT, false);
        back.setPadding(Ui.dp(this, 12), 0, Ui.dp(this, 12), 0);
        back.setOnClickListener(v -> finish());
        bar.addView(back);
        bar.addView(Ui.text(this, "Poy", 26, Ui.TEXT, true));
        root.addView(bar);

        TextView hint = Ui.text(this, "Tap an item to tick it · press and hold to rename or delete", 13, Ui.DIM, false);
        hint.setPadding(pad, 0, pad, Ui.dp(this, 4));
        root.addView(hint);

        ScrollView scroll = new ScrollView(this);
        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(pad, 0, pad, pad);
        scroll.addView(content);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));
        setContentView(root);
    }

    @Override
    protected void onResume() {
        super.onResume();
        refresh();
    }

    private void refresh() {
        content.removeAllViews();
        for (String[] l : LISTS) section(l[0], l[1]);
    }

    private void section(String list, String title) {
        List<TaskDb.Item> items = TaskDb.get(this).items(list);
        int checked = 0;
        for (TaskDb.Item i : items) if (i.checked) checked++;

        LinearLayout head = new LinearLayout(this);
        head.setGravity(Gravity.CENTER_VERTICAL);
        head.setPadding(Ui.dp(this, 4), Ui.dp(this, 20), 0, Ui.dp(this, 8));
        head.addView(Ui.text(this, title, 20, Ui.ACCENT, true), new LinearLayout.LayoutParams(0, -2, 1));
        head.addView(Ui.text(this, items.isEmpty() ? "" : checked + " of " + items.size(), 14, Ui.DIM, false));
        content.addView(head);

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackground(Ui.round(Ui.CARD, Ui.dp(this, 16)));
        card.setPadding(Ui.dp(this, 14), Ui.dp(this, 2), Ui.dp(this, 14), Ui.dp(this, 12));

        if (items.isEmpty()) {
            TextView empty = Ui.text(this, "No items yet.", 15, Ui.DIM, false);
            empty.setPadding(0, Ui.dp(this, 12), 0, Ui.dp(this, 4));
            card.addView(empty);
        }
        for (int i = 0; i < items.size(); i++) {
            if (i > 0) {
                View sep = new View(this);
                sep.setBackgroundColor(Ui.LINE);
                card.addView(sep, new LinearLayout.LayoutParams(-1, 1));
            }
            card.addView(itemRow(items.get(i)));
        }

        LinearLayout actions = new LinearLayout(this);
        TextView add = Ui.button(this, "＋  Add item", Ui.ACCENT, Ui.BG);
        add.setOnClickListener(v -> itemDialog(list, title, null));
        TextView reset = Ui.button(this, "Uncheck all", Ui.LINE, checked > 0 ? Ui.TEXT : Ui.DONE);
        reset.setOnClickListener(v -> {
            TaskDb.get(this).uncheckAll(list);
            refresh();
        });
        LinearLayout.LayoutParams a1 = new LinearLayout.LayoutParams(0, -2, 1);
        LinearLayout.LayoutParams a2 = new LinearLayout.LayoutParams(0, -2, 1);
        a2.leftMargin = Ui.dp(this, 10);
        actions.addView(add, a1);
        actions.addView(reset, a2);
        LinearLayout.LayoutParams alp = new LinearLayout.LayoutParams(-1, -2);
        alp.topMargin = Ui.dp(this, 12);
        card.addView(actions, alp);
        content.addView(card);
    }

    private View itemRow(TaskDb.Item it) {
        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(Ui.dp(this, 4), Ui.dp(this, 12), Ui.dp(this, 4), Ui.dp(this, 12));

        TextView box = Ui.text(this, it.checked ? "✓" : "", 15, Ui.BG, true);
        box.setGravity(Gravity.CENTER);
        GradientDrawable sq = new GradientDrawable();
        sq.setCornerRadius(Ui.dp(this, 6));
        if (it.checked) sq.setColor(Ui.ACCENT); else sq.setStroke(Ui.dp(this, 2), Ui.DIM);
        box.setBackground(sq);
        row.addView(box, new LinearLayout.LayoutParams(Ui.dp(this, 24), Ui.dp(this, 24)));

        TextView t = Ui.text(this, it.title, 17, it.checked ? Ui.DONE : Ui.TEXT, false);
        if (it.checked) t.setPaintFlags(t.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, -2, 1);
        lp.leftMargin = Ui.dp(this, 14);
        row.addView(t, lp);

        row.setOnClickListener(v -> {
            TaskDb.get(this).setChecked(it.id, !it.checked);
            refresh();
        });
        row.setOnLongClickListener(v -> {
            itemDialog(null, null, it);
            return true;
        });
        return row;
    }

    /** Add a new item to a list, or rename / delete an existing one. */
    private void itemDialog(String list, String listTitle, TaskDb.Item existing) {
        EditText name = new EditText(this);
        name.setHint("Item name");
        name.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_SENTENCES);
        name.setImeOptions(EditorInfo.IME_ACTION_DONE);
        name.setTextColor(Ui.TEXT);
        name.setHintTextColor(Ui.DIM);
        if (existing != null) {
            name.setText(existing.title);
            name.setSelection(existing.title.length());
        }
        LinearLayout box = new LinearLayout(this);
        box.setPadding(Ui.dp(this, 22), Ui.dp(this, 8), Ui.dp(this, 22), 0);
        box.addView(name, new LinearLayout.LayoutParams(-1, -2));

        AlertDialog.Builder b = new AlertDialog.Builder(this, android.R.style.Theme_DeviceDefault_Dialog_Alert)
                .setTitle(existing == null ? "Add to " + listTitle : "Edit item")
                .setView(box)
                .setPositiveButton("Save", null)
                .setNegativeButton("Cancel", null);
        if (existing != null) {
            b.setNeutralButton("Delete", (d, w) -> new AlertDialog.Builder(this, android.R.style.Theme_DeviceDefault_Dialog_Alert)
                    .setTitle("Delete item?")
                    .setMessage("“" + existing.title + "” will be removed from the list.")
                    .setPositiveButton("Delete", (d2, w2) -> { TaskDb.get(this).deleteItem(existing.id); refresh(); })
                    .setNegativeButton("Cancel", null)
                    .show());
        }
        AlertDialog dlg = b.create();
        dlg.setOnShowListener(d -> dlg.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String s = name.getText().toString().trim();
            if (s.isEmpty()) { name.setError("Type an item first"); return; }
            if (existing == null) TaskDb.get(this).addItem(list, s);
            else TaskDb.get(this).renameItem(existing.id, s);
            dlg.dismiss();
            refresh();
        }));
        if (dlg.getWindow() != null) dlg.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE);
        dlg.show();
        name.requestFocus();
    }
}
