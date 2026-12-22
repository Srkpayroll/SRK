SRK ONE — TITLE BAR CONFLICT FIXED FINAL

Main product name: SRK ONE
Subtitle: ALL-IN-ONE MANAGEMENT SYSTEM

What changed:
- Corrected visible brand casing to SRK ONE.
- Added one authoritative final main-header CSS override at the end of the document so earlier/later conflicting titlebar rules cannot shrink the main header.
- Scoped the override only to #appShell > .top-header. Page/module titlebars are not targeted.
- Improved SRK ONE wordmark, logo, subtitle, logged-in username, Search 1 / Search 2 balance.
- Logout fully highlights on mouse hover and keyboard focus.
- Search IDs bnoUnicodeSearch and employeeSearch are unchanged.

Important preservation choice:
- Existing titlebar/page-layout CSS was retained rather than broadly deleted because some rules are shared with other page layouts. The new final override controls only the main application header.
- No JavaScript, database, payroll calculations, module handlers or search code was changed.

Static checks:
- Inline JS blocks before/after: 34 / 34.
- All inline JavaScript byte-for-byte unchanged: YES.
- Node syntax errors: 0.
- No live browser/Supabase test performed.

Deploy:
1. Back up current index.html.
2. Replace only index.html.
3. Keep manifest.webmanifest, sw.js and icons unchanged.
4. Hard refresh / close and reopen PWA.
5. Test Search 1, Search 2, logged-in name, logout hover and page titlebars.
