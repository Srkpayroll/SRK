SRK ONE — FINAL UPDATE BRANDING + SEARCH SPEED OPTIMIZATION +
INSTALLATION GUIDE

PRODUCT NAME: SRK One DESCRIPTOR: All-in-One Management System
DEVELOPER: SUNIL RAMESH KANASIYA

============================================================ 1. SOFTWARE
IDENTITY AND BRANDING
============================================================

Final Software Name: SRK One

Tagline: All-in-One Management System

Developer: SUNIL RAMESH KANASIYA

The existing SRK Payroll application is being presented under the new
product name SRK One. This is a branding update to the existing
software, not a new or separate payroll application.

Update the product name wherever the application displays its identity,
including: - Login Page - Application Header - Sidebar - Home
Dashboard - Page titles and application title - Reports and available
print layouts - Bill Print and Recovery Slip - Footer and Developer
Details - PWA / Installed App Name

Use the developer name exactly as: SUNIL RAMESH KANASIYA

FONT AND APPEARANCE - Use a clean, readable and slightly distinctive
system-font stack: Aptos, Segoe UI, Trebuchet MS, Arial, sans-serif. -
Do not require external font downloads. - Keep the developer name clear
and stylish without reducing readability. - Keep the interface readable
on desktop and mobile. - Retain the existing SRK logo unless a logo
change is specifically required. - Do not redesign or remove existing
working screens merely for branding.

============================================================ 2. SEARCH
SPEED OPTIMIZATION
============================================================

The Search Speed Update is based on the existing SRK Payroll HTML. It is
not a newly created or separate payroll system.

Search changes described for this update: 1. Search 1 (BNO / Unicode):
request required profile columns instead of fetching every column with
select(*), where supported by the existing code. 2. Search 2: optimize
local employee-list search processing. 3. Reduce Search 2 debounce from
450 ms to 180 ms. 4. Avoid unnecessary Cloud lookup when a matching
local result is found. 5. Retain the existing Cloud fallback when an
employee is not found in the local list, so records available on another
computer can still be searched.

Actual search speed depends on the computer, internet connection,
browser cache, local data and Supabase response time.

============================================================ 3. EXISTING
MODULES AND FUNCTIONS TO PRESERVE
============================================================

The existing working software contains or is intended to retain these
modules and functions:

1.  Login / Logout and User Session
2.  Employee Activation
3.  Password Recovery Code
4.  Profile — employee personal details and existing profile fields
5.  Salary — existing salary records, calculations and correction logic
6.  Petrol — existing petrol records, calculations and reports
7.  Reward
8.  Bank
9.  Bill Register
10. Leave
11. Documents
12. Reports and available filters
13. Excel / Word Export
14. Backup and Restore functions
15. User Management
16. Roles and Module Permissions
17. Single Window / One Login
18. Supabase Connection and Data Synchronization
19. Existing data-handling functions

IMPORTANT: Branding and Search updates must not intentionally remove
existing modules, fields, calculations, records, permissions or working
functions.

A list of preserved functions is not proof that every function has been
live-tested. Functional verification must be performed separately.

============================================================ 4. WHAT
MUST NOT BE CHANGED WITHOUT APPROVAL
============================================================

Do not unnecessarily change: - Salary calculations, salary history or
correction logic. - Petrol calculations, petrol history or reports. -
Profile fields or employee personal data. - Bank, Reward, Bill, Leave
and Documents records. - Reports, filters, Excel / Word Export and
Backup. - Login, Activation and Password Recovery logic. - Single Window
/ One Login behavior. - Supabase URL, anon key or database
configuration. - Existing database tables, columns or stored records. -
RLS policies and server-side permissions. - User roles and module access
rules.

Only make the requested branding, typography or search-related changes.
Do not rewrite unrelated modules.

============================================================ 5. PWA
MANIFEST — SRK ONE
============================================================

The final manifest should use the SRK One identity while retaining the
existing PWA behavior and icon paths.

Recommended manifest content:

{ “id”: “./”, “name”: “SRK One — All-in-One Management System”,
“short_name”: “SRK One”, “description”: “All-in-One Employee, Payroll,
Personal Data and Registers Management”, “start_url”: “./”, “scope”:
“./”, “display”: “standalone”, “display_override”: [ “standalone”,
“minimal-ui” ], “orientation”: “any”, “background_color”: “#f3f6fa”,
“theme_color”: “#17365d”, “launch_handler”: { “client_mode”: [
“navigate-existing”, “auto” ] }, “icons”: [ { “src”:
“./icons/srk-192.png”, “sizes”: “192x192”, “type”: “image/png”,
“purpose”: “any” }, { “src”: “./icons/srk-512.png”, “sizes”: “512x512”,
“type”: “image/png”, “purpose”: “any” }, { “src”: “./icons/srk-512.png”,
“sizes”: “512x512”, “type”: “image/png”, “purpose”: “maskable” } ] }

Browser support for PWA launch behavior can vary. The manifest cannot
force all browser windows or different devices to merge into one window.

============================================================ 6. GITHUB
INSTALLATION / DEPLOYMENT
============================================================

STEP 1 — BACKUP Before deployment, download and safely retain the
currently deployed: - index.html - manifest.webmanifest

STEP 2 — REPLACE FILES From the final update package: - Replace the
repository-root index.html with the approved SRK One HTML. - Replace the
repository-root manifest.webmanifest with the SRK One manifest.

STEP 3 — KEEP THESE FILES Unless a separate update specifically requires
them, retain: - sw.js - icons folder - icons/srk-192.png -
icons/srk-512.png

Do not delete or rename existing required files.

STEP 4 — COMMIT Commit the updated files to the correct GitHub branch
and wait for GitHub Pages deployment to complete.

STEP 5 — REFRESH THE INSTALLED APP 1. Close the existing SRK app window.
2. Reopen the installed app while connected to the internet. 3. If the
old app label remains, remove the old home-screen shortcut and install
the app again from Chrome. 4. If the browser shows an old cached page,
perform a hard refresh (Ctrl + F5 on desktop).

Keep the backup until the deployed application has been checked.

============================================================ 7.
VALIDATION AND FUNCTIONAL TESTING
============================================================

A JavaScript syntax check can identify syntax errors, but it does not
prove that all application modules work correctly.

Perform real testing for: 1. Admin and Employee Login 2. Employee
Activation and Password Recovery 3. Profile Add / Update / Search 4.
Salary entry, calculation and correction 5. Petrol entry, calculation
and reports 6. Bank, Reward and Bill Register 7. Leave and Documents 8.
Reports and filters 9. Excel / Word Export 10. Backup and Restore 11.
User Management and Permissions 12. Single Window / One Login behavior
13. Search 1 and Search 2 14. Insert, Update and Delete synchronization
across computers 15. Desktop browser and installed PWA 16. Mobile
browser and installed app 17. Search performance with the actual
employee dataset, including 800+ employee records where applicable

Do not describe a module as live-tested or fully verified unless that
specific test has actually been completed.

============================================================ 8. SECURITY
============================================================

-   Never place the Supabase service_role key in HTML or GitHub.
-   Do not disable existing Supabase RLS policies.
-   Preserve server-side authorization and permissions.
-   Do not weaken Login or Password Recovery security.
-   Protect employee personal data, bank details and payroll records.
-   Keep Supabase authentication and database configuration secure.

============================================================ 9. FINAL
UPDATE POLICY
============================================================

SRK One is intended to manage all of the following in one application: -
Employee Personal Data - Payroll and Salary Records - Financial
Details - Bank and Petrol Records - All types of Registers - Bills,
Rewards and Leave - Documents, Reports and Exports - User Management and
Permissions

For every future update: 1. Use the latest confirmed working HTML as the
base. 2. Add only the feature or correction requested. 3. Do not remove
or unnecessarily rewrite old working functions. 4. Do not change
existing calculations or database fields without approval. 5. Compare
the old and updated code before delivery. 6. Run syntax checks and test
the affected module’s actual workflow. 7. Keep a backup of the previous
working version. 8. Clearly disclose what was changed and what was not
tested.

============================================================ FINAL
SOFTWARE IDENTITY
============================================================

SRK One ALL-IN-ONE MANAGEMENT SYSTEM

DEVELOPED BY SUNIL RAMESH KANASIYA
