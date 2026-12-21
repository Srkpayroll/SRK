SRK PAYROLL — COMPLETE WEBSITE + SHORTCUT (PWA) + ANDROID APK BUILD SETUP

PACKAGE CONTENTS
- index.html: current full payroll website with transparent circular SRK logo embedded.
- manifest.webmanifest + sw.js + icons/: installable website shortcut (PWA).
- android-project/: Android Studio WebView source project.
- .github/workflows/build-srk-apk.yml: GitHub Actions workflow to build APK.

A) GITHUB WEBSITE UPDATE
1. Extract this ZIP on your phone/computer.
2. Open repository: https://github.com/Srkpayroll/SRK-BOSS
3. Upload ALL CONTENTS from this extracted folder into repository ROOT (not the outer ZIP).
4. Replace same-name files and folders. Keep index.html, manifest.webmanifest, sw.js, icons/, android-project/, and .github/ at root.
5. Repository Settings > Pages: Deploy from branch, main, /(root). Save.
6. Wait for GitHub Pages deployment, then open https://srkpayroll.github.io/SRK-BOSS/

B) WEBSITE SHORTCUT / PWA ON ANDROID
1. Open the website above in Chrome (not inside the GitHub file viewer).
2. Tap Chrome menu ⋮ > Install app. If that option is not shown, choose Add to Home screen.
3. Confirm Install/Add. SRK Payroll icon will appear on the home screen and open in app-like standalone view.

C) APK BUILD USING GITHUB ACTIONS
1. Ensure the complete package contents including android-project/ and .github/ are uploaded to the same repository root.
2. Open GitHub repository > Actions.
3. Select “Build SRK Payroll APK”.
4. Tap “Run workflow” > select main > Run workflow.
5. Wait until the workflow turns green (Success).
6. Open that successful run > Artifacts > SRK-Payroll-Android-APK and download the artifact ZIP.
7. Extract it; install app-debug.apk on Android. If Android asks, allow “Install unknown apps” for the browser/file manager used.

IMPORTANT
- This package contains Android project SOURCE, not a precompiled APK. GitHub Actions builds the APK.
- The Android app is a WebView wrapper that opens the live website URL. First login and cloud data use require internet. PWA caches the app shell only; it does not cache Supabase payroll/auth data.
- Keep Supabase settings and policies unchanged. Never place a Supabase service_role key in client HTML.
- Before replacing the live index.html, keep a backup of the current deployed file.
