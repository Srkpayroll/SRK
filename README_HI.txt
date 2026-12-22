SRK PAYROLL — SINGLE WINDOW + ONE ACTIVE LOGIN UPDATE

FILES
- index.html: full existing SRK Payroll HTML, based on the latest Recovery Persistent Code file. The update is additive.
- manifest.webmanifest: adds PWA launch_handler with navigate-existing so supported Chromium PWA launches reuse the existing app window.
- sw.js: cache version bumped to v4; only app shell/static libraries are cached. Supabase/auth/payroll data are never cached.

GITHUB PAGES DEPLOYMENT
1. First download/keep a backup of the current GitHub index.html.
2. Replace root index.html with this package's index.html.
3. Replace root manifest.webmanifest and sw.js with the included files.
4. Keep the existing icons folder and these exact files: icons/srk-192.png and icons/srk-512.png. Do not delete other files.
5. Commit the three files. Wait for Pages deployment.
6. In Chrome, close all old SRK Payroll app windows. Reopen the installed PWA once online so the new manifest/service worker is read. If launch behavior is cached, remove the old installed shortcut and install it again from Chrome.

BEHAVIOUR
- When supported, launching the installed PWA again navigates/focuses the existing app window rather than opening another app window.
- On a successful new login in another SRK Payroll tab/window, the previous tab is locally disabled and returned to the login screen. It deliberately does NOT call Supabase signOut from the old tab, because Supabase auth storage is shared between same-origin tabs and signing out there could terminate the new login too.
- Last visited module is saved per login ID and restored after the next successful login, subject to that user's module permissions.
- The service worker does not cache Supabase/Auth/API/payroll records.

IMPORTANT LIMITS / TESTING
- PWA launch_handler support depends on the browser and on opening the installed app shortcut. A normal browser bookmark/desktop URL shortcut may still open a separate browser tab; web pages cannot force Chrome to merge arbitrary windows.
- The one-active-window rule is browser-local coordination, not a replacement for Supabase RLS/server-side authorization. It does not enforce one login across different browsers/devices.
- HTML JavaScript syntax is checked; this package has not been live-tested against the user's Supabase project or installed Chrome PWA.
