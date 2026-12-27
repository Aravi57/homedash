# Aravi's Daybook

A personal home-screen dashboard: to-do list with repeating tasks and reminders, Poy
checklists, travel essentials, trip planner, workout logger and vehicle service / document
reminders, with optional AI quick add and encrypted cloud sync.

- **Website:** `web/index.html`, one self-contained page, published to GitHub Pages from `web/`
  by `.github/workflows/pages.yml`. It works on a phone, iPad or PC; use "Add to Home Screen"
  to install it like an app.
- **Android app:** a thin WebView wrapper in `app/` that loads the same page and adds a home
  launcher, app drawer, reminders and file backups. See `WRAPPER-NOTES.md`; build with
  `build.sh` (needs `keystore.jks` and `keystore.pass`, which are kept out of the repository).

## Your data

Everything is stored on the device. Nothing leaves it unless you turn on:

- **Cloud sync** (Settings): lists are encrypted on the device (AES-GCM, key derived from your
  sync code) and stored in a Supabase table that can only be reached through three functions.
  The server never sees the code or the lists. The Supabase key in the page is the public
  "publishable" key and only allows calling those functions.
- **AI** (Settings): your own API key for Claude, OpenAI, Gemini or OpenRouter. It stays in that
  browser / device and is never included in backups or sync.
