# Aravi's Daybook final APK: what the Android wrapper must provide

The app is `web/index.html`. The final APK is a thin native wrapper (one WebView activity,
registered as the HOME launcher) that loads that page from its assets. The page calls these
methods on a JavaScript interface named `Android` when it exists:

| Method | Used for |
|---|---|
| `apps()` → JSON `[{label, pkg, activity, icon}]` (icon as a `data:` PNG URL) | Apps drawer |
| `launch(pkg, activity)` | Opening an app from the drawer |
| `legacyData()` → JSON `{tasks:[...], items:[...]}` or `null` | One-time import of tasks / Poy items from the old native HomeDash (SQLite `tasks.db`) |
| `setKeepScreenOn(boolean)` | "Keep screen on" button: add / clear `FLAG_KEEP_SCREEN_ON` on the activity window (on the UI thread) |
| `writeBackup(name, json)` → path or `"ERROR: …"` | Daily / manual backup to Documents/HomeDash (falls back to the app's own folder until storage permission is granted); keeps 14 |
| `listBackups()` / `readBackup(name)` | Restore screen |
| `setReminders(json [{id, at, title}])` | Task reminders as exact alarms; saved so `Reminders` reschedules after reboot |
| `testReminder()` | Settings → Test reminder: a sample reminder in 5 seconds |
| `share(text)` | Share a trip or Poy list (Android share sheet) |
| `setDarkBars(boolean)` | Status / navigation bar colours when the in-app theme is Light or Dark |

| `httpRequest(id, method, url, headersJson, body)` | AI and cloud sync over HTTPS, done natively; the reply comes back via `window.homedashHttp(id, status, text)`. Only an allow-list of hosts is permitted (AI providers and the Supabase project) |
| `exportBackup(name, json)` / `importBackup()` | Save a copy / restore through Android's file picker (results come back via `window.homedashExported(ok)` / `window.homedashRestore(text)`) |

Implemented in `app/src/com/aravi/homedash/DashboardActivity.java` and `Reminders.java`.

**v2.3 (25 Nov 2026):** Play Protect blocked v2.1/2.2 outright. v2.3 declares **no permissions at all**
(no storage, no boot receiver, no wake lock), is signed with a new key (`keystore.jks`, CN=HomeDash;
the old CarDash key is kept as `keystore-old-cardash.jks`), and keeps automatic backups in the app's
own folder with "Save a copy" via the file picker for copies that survive an uninstall.
Reminders are re-set each time the home screen starts (it starts at boot, being the launcher).

**v2.4 (26 Nov 2026):** adds the INTERNET permission (its only permission) for AI quick add and cloud sync, through `httpRequest` with a host allow-list. Same key as v2.3.

**v2.6:** the ✨ mic was removed again (no microphone permission). `httpRequest` still accepts a base64 body when the header `x-hd-body-base64: 1` is set.

The wrapper must also:
- Call `window.homedashBack()` when Back is pressed (the page handles it; Back never leaves the home screen).
- Enable DOM storage (`localStorage` holds all data) and JavaScript.
- Keep the package name `com.aravi.homedash` and the same signing key, so it installs as an update and can read the old `tasks.db`.
- Re-apply keep-screen-on when the activity resumes (the page calls `setKeepScreenOn` again on `visibilitychange`).

**v2.6 reminders:** the notification channel is `reminders_v2` (silent channel, vibrates, high importance); `Reminders` plays the phone's notification tone itself on the alarm stream for up to 6 s, because MIUI often mutes sideloaded apps' notification sounds.
