SRK PAYROLL - SEARCH SPEED UPDATE

Is update mein sirf index.html badli gayi hai.

Badlav:
1. Search 1 BNO lookup ab profile table ke sabhi columns (*) download nahi karta. Sirf zaroori columns aur data payload leta hai.
2. Search 2 mein local employee list ko ek hi baar scan kiya jata hai; debounce 450ms se 180ms kiya gaya hai.
3. Local result milne par dobara wahi search aur anavashyak Cloud lookup nahi chalta.
4. Purane modules, payroll calculations, reports, permissions, login, activation, recovery aur Single Window code ko is patch mein nahi badla gaya.

Install:
1. GitHub ki current index.html ka backup rakhein.
2. Is package ki index.html ko repository root mein purani index.html ki jagah upload karein.
3. Is Search-only update ke liye sw.js aur manifest.webmanifest ko badalne ki zaroorat nahi.
4. GitHub Pages deploy hone ke baad app ko band karke dobara kholen / Ctrl+F5 karein.

Validation:
- 33 inline JavaScript blocks ka Node syntax check hua: 0 syntax errors.
- Live browser, Supabase aur 800+ employee search runtime test is environment mein nahi hua.
- Agar Search 2 local cache mein employee nahi paata, to existing cloud fallback chalta rahega (5 parallel field queries); ise jaanbujhkar preserve kiya gaya hai taaki dusre computer par naye employee mil saken.
