// Lets Aravi's Daybook open without internet. Only this site's own files are kept; your data never passes through here.
// Pages: always the newest from the network, the kept copy when offline or when the network takes over 5 seconds.
// Fonts and icons: the kept copy first.
const CACHE = "homedash-v1";
const SHELL = ["./", "manifest.webmanifest", "icons/icon-192.png"];

self.addEventListener("install", e => {
  e.waitUntil(caches.open(CACHE).then(c => c.addAll(SHELL.map(u => new Request(u, { cache: "reload" })))).then(() => self.skipWaiting()));
});
self.addEventListener("activate", e => {
  e.waitUntil(caches.keys().then(ks => Promise.all(ks.filter(k => k.startsWith("homedash-") && k !== CACHE).map(k => caches.delete(k)))).then(() => self.clients.claim()));
});

async function page(e) {
  const c = await caches.open(CACHE);
  const fresh = fetch(new URL("./", self.registration.scope), { cache: "no-cache" }).then(async r => { if (r.ok) await c.put("./", r.clone()); return r; });
  e.waitUntil(fresh.catch(() => {}));
  const slow = new Promise(r => setTimeout(r, 5000)).then(() => c.match("./"));
  try { return (await Promise.race([fresh, slow])) || await fresh; }
  catch (err) { const kept = await c.match("./"); if (kept) return kept; throw err; }
}
async function asset(req) {
  const c = await caches.open(CACHE), kept = await c.match(req);
  if (kept) return kept;
  const r = await fetch(req); if (r.ok) await c.put(req, r.clone());
  return r;
}
self.addEventListener("fetch", e => {
  const u = new URL(e.request.url), root = new URL(self.registration.scope);
  if (e.request.method !== "GET" || u.origin !== root.origin || !u.pathname.startsWith(root.pathname)) return;
  const rest = u.pathname.slice(root.pathname.length);
  if (e.request.mode === "navigate" && (rest === "" || rest === "index.html")) e.respondWith(page(e));
  else if (/^(fonts|icons)\//.test(rest)) e.respondWith(asset(e.request));
});
