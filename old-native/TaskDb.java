package com.aravi.homedash;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/** To-do tasks, stored only on this phone (SQLite). Dates are yyyy-MM-dd. */
public class TaskDb extends SQLiteOpenHelper {

    public static class Task {
        public long id;
        public String title;
        public String due;     // yyyy-MM-dd
        public boolean done;
    }

    private static TaskDb instance;

    public static synchronized TaskDb get(Context c) {
        if (instance == null) instance = new TaskDb(c.getApplicationContext());
        return instance;
    }

    private TaskDb(Context c) {
        super(c, "tasks.db", null, 2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE tasks (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT NOT NULL, "
                + "due TEXT NOT NULL, done INTEGER NOT NULL DEFAULT 0, created INTEGER NOT NULL)");
        db.execSQL("CREATE INDEX tasks_due ON tasks(due)");
        createChecklist(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        if (oldV < 2) createChecklist(db);
    }

    /** Reusable checklists (e.g. "to" = To Poy, "from" = From Poy). Items stay; only ticks change. */
    private static void createChecklist(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE checklist (id INTEGER PRIMARY KEY AUTOINCREMENT, list TEXT NOT NULL, "
                + "title TEXT NOT NULL, checked INTEGER NOT NULL DEFAULT 0, created INTEGER NOT NULL)");
        db.execSQL("CREATE INDEX checklist_list ON checklist(list)");
    }

    // ------------------------------------------------------------- checklists

    public static class Item {
        public long id;
        public String title;
        public boolean checked;
    }

    public List<Item> items(String list) {
        List<Item> out = new ArrayList<>();
        try (Cursor c = getReadableDatabase().query("checklist", new String[]{"id", "title", "checked"},
                "list=?", new String[]{list}, null, null, "created ASC")) {
            while (c.moveToNext()) {
                Item i = new Item();
                i.id = c.getLong(0);
                i.title = c.getString(1);
                i.checked = c.getInt(2) == 1;
                out.add(i);
            }
        }
        return out;
    }

    public void addItem(String list, String title) {
        ContentValues v = new ContentValues();
        v.put("list", list);
        v.put("title", title.trim());
        v.put("checked", 0);
        v.put("created", System.currentTimeMillis());
        getWritableDatabase().insert("checklist", null, v);
    }

    public void setChecked(long id, boolean checked) {
        ContentValues v = new ContentValues();
        v.put("checked", checked ? 1 : 0);
        getWritableDatabase().update("checklist", v, "id=?", new String[]{String.valueOf(id)});
    }

    public void renameItem(long id, String title) {
        ContentValues v = new ContentValues();
        v.put("title", title.trim());
        getWritableDatabase().update("checklist", v, "id=?", new String[]{String.valueOf(id)});
    }

    public void deleteItem(long id) {
        getWritableDatabase().delete("checklist", "id=?", new String[]{String.valueOf(id)});
    }

    public void uncheckAll(String list) {
        ContentValues v = new ContentValues();
        v.put("checked", 0);
        getWritableDatabase().update("checklist", v, "list=?", new String[]{list});
    }

    // ------------------------------------------------------------- dates

    static final SimpleDateFormat ISO = new SimpleDateFormat("yyyy-MM-dd", Locale.ROOT);

    public static String today() {
        synchronized (ISO) { return ISO.format(new Date()); }
    }

    public static String format(Calendar c) {
        synchronized (ISO) { return ISO.format(c.getTime()); }
    }

    public static Calendar parse(String iso) {
        Calendar c = Calendar.getInstance();
        try { synchronized (ISO) { c.setTime(ISO.parse(iso)); } } catch (Exception ignored) { }
        return c;
    }

    /** "Today", "Tomorrow", "Yesterday" or e.g. "Fri, 28 Nov". */
    public static String friendly(String iso) {
        Calendar d = parse(iso), t = Calendar.getInstance();
        long days = Math.round((startOfDay(d) - startOfDay(t)) / 86400000.0);
        if (days == 0) return "Today";
        if (days == 1) return "Tomorrow";
        if (days == -1) return "Yesterday";
        return new SimpleDateFormat("EEE, d MMM", Locale.getDefault()).format(d.getTime());
    }

    private static long startOfDay(Calendar c) {
        Calendar x = (Calendar) c.clone();
        x.set(Calendar.HOUR_OF_DAY, 0); x.set(Calendar.MINUTE, 0);
        x.set(Calendar.SECOND, 0); x.set(Calendar.MILLISECOND, 0);
        return x.getTimeInMillis();
    }

    // ------------------------------------------------------------- queries

    public long add(String title, String due) {
        ContentValues v = new ContentValues();
        v.put("title", title.trim());
        v.put("due", due);
        v.put("done", 0);
        v.put("created", System.currentTimeMillis());
        return getWritableDatabase().insert("tasks", null, v);
    }

    public void setDone(long id, boolean done) {
        ContentValues v = new ContentValues();
        v.put("done", done ? 1 : 0);
        getWritableDatabase().update("tasks", v, "id=?", new String[]{String.valueOf(id)});
    }

    public void update(long id, String title, String due) {
        ContentValues v = new ContentValues();
        v.put("title", title.trim());
        v.put("due", due);
        getWritableDatabase().update("tasks", v, "id=?", new String[]{String.valueOf(id)});
    }

    public void delete(long id) {
        getWritableDatabase().delete("tasks", "id=?", new String[]{String.valueOf(id)});
    }

    /** Tasks due on one day: open ones first, then done ones, each in the order added. */
    public List<Task> forDay(String day) {
        return query("due=?", new String[]{day}, "done ASC, created ASC");
    }

    /** Every task, ordered by date, open before done. */
    public List<Task> all() {
        return query(null, null, "due ASC, done ASC, created ASC");
    }

    private List<Task> query(String where, String[] args, String order) {
        List<Task> out = new ArrayList<>();
        try (Cursor c = getReadableDatabase().query("tasks", new String[]{"id", "title", "due", "done"},
                where, args, null, null, order)) {
            while (c.moveToNext()) {
                Task t = new Task();
                t.id = c.getLong(0);
                t.title = c.getString(1);
                t.due = c.getString(2);
                t.done = c.getInt(3) == 1;
                out.add(t);
            }
        }
        return out;
    }
}
