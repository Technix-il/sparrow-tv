# Sparrow TV 🐦📺

## ⬇️ הורדת קבצי התקנה

**לחצו על הקישור של המכשיר שלכם — הקובץ יורד מיד. גרסה 0.1.0:**

| מכשיר | הורדה | איך מתקינים |
|---|---|---|
| 🤖 **אנדרואיד / Android TV** | **[⬇️ SparrowTV-android.apk](https://github.com/Technix-il/sparrow-tv/releases/download/v0.1.0/SparrowTV-android.apk)** | מורידים את ה־APK ופותחים אותו במכשיר, מאשרים התקנה. בטלוויזיה: דרך אפליקציית Downloader או דיסק און קי |
| 🪟 **Windows** | **[⬇️ SparrowTV-0.1.0-win-x64.exe](https://github.com/Technix-il/sparrow-tv/releases/download/v0.1.0/SparrowTV-0.1.0-win-x64.exe)** | לוחצים פעמיים על הקובץ. אם מופיעה אזהרה: "מידע נוסף" ← "הפעל בכל זאת" |
| 🍏 **Mac** | **[⬇️ SparrowTV-0.1.0-mac-arm64.dmg](https://github.com/Technix-il/sparrow-tv/releases/download/v0.1.0/SparrowTV-0.1.0-mac-arm64.dmg)** | פותחים את ה־DMG, גוררים את האפליקציה לתיקיית **Applications** (לא לפתוח מתוך ה־DMG). בפעם הראשונה: לחיצה ימנית על האפליקציה ב־Applications ← **פתח** ← **פתח**. אם מופיע "is damaged": פותחים Terminal ומריצים בדיוק: `xattr -cr "/Applications/Sparrow TV.app"` ואז פותחים שוב |
| 🐧 **Linux** | **[⬇️ AppImage](https://github.com/Technix-il/sparrow-tv/releases/download/v0.1.0/SparrowTV-0.1.0-linux-x86_64.AppImage)** · **[⬇️ deb](https://github.com/Technix-il/sparrow-tv/releases/download/v0.1.0/SparrowTV-0.1.0-linux-amd64.deb)** | AppImage: נותנים הרשאת הפעלה ולוחצים. deb: מתקינים כמו כל חבילה |
| 📺 **LG webOS** | **[⬇️ tv.sparrow.app_0.1.0_all.ipk](https://github.com/Technix-il/sparrow-tv/releases/download/v0.1.0/tv.sparrow.app_0.1.0_all.ipk)** | מתקינים דרך Developer Mode בטלוויזיה (הסבר מלא למטה) |
| 🔷 **Samsung Tizen** | **[⬇️ SparrowTV-tizen-project.zip](https://github.com/Technix-il/sparrow-tv/releases/download/v0.1.0/SparrowTV-tizen-project.zip)** | סמסונג דורשת חתימה אישית ב־Tizen Studio במחשב (הסבר ב־`tizen/README.md`) |
| 🍎 **iPhone / iPad** | **[🌐 פתיחה בדפדפן](https://technix-il.github.io/sparrow-tv/)** | פותחים בספארי ← שיתוף ← **הוספה למסך הבית**. זה מתקין את האפליקציה ועובד גם בלי רשת |

> 🔄 **עדכונים:** מתקינים פעם אחת בלבד. אחר כך לא צריך להתקין שוב — מתוך האפליקציה, בתפריט **עדכון**, היא מתחברת לריפו הזה ומתעדכנת לבד לגרסה החדשה. גרסה חדשה יוצאת פעם בחודש.
>
> כל הגרסאות: [Releases](https://github.com/Technix-il/sparrow-tv/releases)

![Sparrow TV](docs/banner.webp)

**נגן מדיה חופשי ונקי, עם לוגו ציפור דרור — חופש וחברות.**

האפליקציה מגיעה **בלי שום ערוץ מובנה**, ככה שהיא לבדה חוקית לגמרי. המשתמש טוען בעצמו קובץ עם הערוצים שלו והכול, מתחבר לשרת המדיה האישי שלו, ומרכז באותה תוכנה גם את שירותי הסטרימינג שלו.

**▶ צפייה בדפדפן:** https://technix-il.github.io/sparrow-tv/

## 🎬 הממשק בפעולה

| 📱 טלפון | 📺 טלוויזיה |
|:--:|:--:|
| ![Sparrow TV בטלפון](docs/phone.webp) | ![Sparrow TV בטלוויזיה](docs/tv.webp) |

אינטרו עם אנימציות וסאונד האוס מלודי, מסך בית עם ערוץ מוביל מתחלף, מדפי קטגוריות, חיפוש מיידי, מועדפים, המשך צפייה, רדיו עם נגן תחתון, VOD ומצב ילדים.

## ✨ מה יש באפליקציה

| | |
|---|---|
| 📂 **טעינת תוכן אישי** | קובץ M3U בגרירה, קישור M3U, Xtream Codes, לוח שידורים EPG/XMLTV, רדיו M3U, קטלוג VOD אישי ב־JSON |
| 🗓️ **לוח שידורים ותזכורות** | EPG/XMLTV מקובץ או קישור: עכשיו/הבא על הכרטיסים ובמדריך, 🔔 תזכורת לתוכנית עתידית (התראת דפדפן, נשמר במכשיר) |
| 📻 **רדיו** | קובץ/קישור M3U של תחנות אודיו (Icecast/MP3/AAC), מדפי קטגוריות, לוגו מ־`tvg-logo`, נגן תחתון שממשיך בין מסכים |
| 🎬 **קטלוג VOD אישי** | קובץ/קישור JSON של המשתמש בלבד: פוסטר, שם, תיאור, עונות ופרקים ב־HLS; נשמר ב־localStorage במכשיר |
| 🏠 **שרת מדיה אישי** | חיבור ל-Jellyfin, Plex, Emby, Nextcloud |
| 🎬 **מרכז שירותים אחד** | Netflix, Disney+, Amazon Prime Video, Apple TV+, אפליקציות מוזיקה ו-YouTube באותה תוכנה — נפתחים באפליקציה הרשמית, כי התוכן שלהם נעול ב-DRM ורק האפליקציה הרשמית מנגנת אותו |
| ⭐ **אישי** | מועדפים, המשך צפייה, חיפוש, פרופילים, מצב ילדים עם קוד |
| 🎮 **שלט רחוק** | ניווט חצים, מספרי ערוצים, OK ארוך לתפריט אפשרויות |
| 🎨 **עיצוב** | כהה, ספקטרום מג'נטה־סיאן וצהוב, עברית RTL מלאה, אנימציות |
| 🔊 **סאונד** | אינטרו עם האוס מלודי מקורי, בלחיצת כפתור |

## 📲 התקנה — קבצים להורדה, לא רק אונליין

כל קבצי ההתקנה נמצאים ב-[Releases](https://github.com/Technix-il/sparrow-tv/releases/latest). גרסה חדשה פעם בחודש.

| מכשיר | קובץ להורדה | סטטוס |
|---|---|---|
| 🪟 **Windows** | `SparrowTV-*-win-*.exe` מתקין + גרסה ניידת (portable) | ✅ נבנה אוטומטית בכל גרסה. לא חתום עדיין — Windows עשוי להציג SmartScreen, לוחצים "מידע נוסף ← הפעל בכל זאת" |
| 🍏 **Mac** | `SparrowTV-*-mac-*.dmg` | ✅ נבנה אוטומטית עם חתימת ad-hoc. לא מאושר Apple (notarization) עדיין — גוררים ל־Applications, פעם ראשונה קליק ימני ← פתיחה. אם מופיע "is damaged", מריצים ב־Terminal: `xattr -cr "/Applications/Sparrow TV.app"` |
| 🐧 **Linux** | `SparrowTV-*-linux-*.AppImage` / `.deb` | ✅ נבנה אוטומטית |
| 🤖 **אנדרואיד / Android TV** | `SparrowTV-android.apk` | ✅ APK להתקנה ישירה (חתימת debug בגרסה 0.1; חתימת חנות בהמשך). בטלוויזיה: Downloader או USB |
| 📺 **LG webOS** | `tv.sparrow.app_*_all.ipk` | ✅ נארז אוטומטית, התקנה ב-Developer Mode (הסבר למטה) |
| 🔷 **Samsung Tizen** | `SparrowTV-tizen-project.zip` | ⚠️ סמסונג דורשת חתימה אישית — מורידים את הפרויקט וחותמים ב-Tizen Studio (הסבר ב-`tizen/README.md`) |
| 🌐 **דפדפן / PWA** | https://technix-il.github.io/sparrow-tv/ | ✅ עובד גם אופליין אחרי טעינה ראשונה. בטלפון: תפריט הדפדפן ← **הוספה למסך הבית** |

### 📺 התקנה בטלוויזיית LG (Developer Mode)
1. בטלוויזיה: LG Content Store ← **Developer Mode** ← התחברות עם חשבון LG Developer ← הפעלת Dev Mode Status + **Key Server**
2. במחשב: `npm install -g @webos-tools/cli`, ואז `ares-setup-device` (כתובת ה-IP של הטלוויזיה, פורט 9922, משתמש `prisoner`) ו-`ares-novacom --device tv --getkey` (הסיסמה מוצגת באפליקציית Developer Mode)
3. `ares-install --device tv tv.sparrow.app_0.1.0_all.ipk`
מצב המפתח נגמר אחרי זמן מוגבל — מאריכים אותו באפליקציית Developer Mode.

## 🚀 התחלה מהירה

1. פותחים את Sparrow TV ועוברים את האינטרו, או מדלגים
2. **הוספת מקור:** גוררים קובץ M3U, מדביקים קישור, או מזינים פרטי Xtream Codes
3. **לוח שידורים:** מוסיפים קישור EPG/XMLTV ורואים מה משודר עכשיו והבא
4. **שרת אישי:** מזינים כתובת Jellyfin/Plex ומתחברים לחשבון שלכם
5. **שירותים:** מוסיפים Netflix, Disney+ ועוד למסך הבית, לחיצה פותחת את האפליקציה הרשמית
6. מסמנים מועדפים, והכול נשמר במכשיר
7. **רדיו:** במסך המקורות טוענים קובץ M3U של תחנות אודיו — מסך הרדיו מתמלא, והנגן התחתון מנגן ברקע
8. **קטלוג VOD אישי:** במסך המקורות טוענים קובץ JSON משלכם (פורמט למטה) — המדף "הקטלוג שלי" מופיע במסך ה־VOD
9. **תזכורת:** במדריך השידורים לוחצים 🔔 על תוכנית עתידית

### פורמט קטלוג VOD אישי (JSON)

הקובץ שלכם בלבד, מהמכשיר או מקישור שלכם. דוגמה מומצאת:

```json
[
  {
    "name": "הסדרה שלי",
    "genre": "דרמה",
    "description": "תיאור קצר",
    "poster": "https://example.com/poster.jpg",
    "seasons": [
      { "season": 1, "episodes": [
        { "title": "פרק 1", "url": "https://example.com/ep1.m3u8" }
      ]}
    ]
  }
]
```

נתמכים גם `title` במקום `name`, `image` במקום `poster`, רשימת `episodes` בלי עונות, או פרק בודד עם `url`. הקטלוג נשמר ב־localStorage במכשיר בלבד.

## 🎮 שלט רחוק ומקלדת

| מקש | במדריך | בצפייה |
|---|---|---|
| חצים | ניווט | ▲▼ החלפת ערוץ · ◄ רשימת ערוצים · ► אפשרויות |
| OK / Enter | צפייה | פרטי הערוץ / תפריט אפשרויות |
| OK ארוך | תפריט אפשרויות לערוץ | תפריט הנגן |
| BACK / Escape | חזרה | חזרה למדריך, השידור ממשיך |
| 0-9 | מעבר לערוץ לפי מספר | מעבר לערוץ לפי מספר |
| / | חיפוש | |
| F | | מסך מלא |

## ⬆️ גרסאות ועדכונים

**פעם בחודש יוצאת גרסה** שמטפלת בבאגים, שדרוגים ושיפורי ממשק, עם רשימת שינויים בעברית. גרסת בטא נבדקת לפני כל שחרור.

- **0.1 ווב** — נגן, M3U/Xtream, EPG, מועדפים, Jellyfin, מרכז שירותים
- **0.2** — אנדרואיד ו-Android TV
- **0.3** — LG webOS וסמסונג Tizen
- **0.4** — Windows/Mac/Linux
- **1.0** — שחרור ראשון מלא

## ⚖️ מקורות וזכויות

המערכת מפותחת מאפס והזכויות של היוצר. **באפליקציה אין שום תוכן מובנה** — לא ערוצים, לא סרטים, לא מוזיקה. מה שהמשתמש טוען לתוכה, מקובץ, מקישור או מהשרת האישי שלו, באחריותו. שירותי סטרימינג מסחריים נפתחים באפליקציות הרשמיות שלהם ודורשים מנוי משלכם.

## 🛠️ פיתוח

```
index.html            האפליקציה (ווב/PWA, נגן, אינטרו, ממשק) — עובד גם כקובץ בודד
electron/             מעטפת Windows/Mac/Linux (Electron)
android/              פרויקט אנדרואיד + Android TV (WebView, Leanback)
webos/                LG webOS (appinfo.json, נארז ל-.ipk)
tizen/                Samsung Tizen (config.xml, חתימה ב-Tizen Studio)
manifest.webmanifest  PWA — התקנה מהדפדפן
sw.js                 Service Worker — עבודה אופליין
.github/workflows/    בניית כל קבצי ההתקנה ושחרור ב-Releases בכל תג גרסה
docs/                 תמונות ובאנר
```

הפיתוח נעשה בגרסאות חודשיות: תיקוני באגים, שדרוג אחד גדול, ושיפורי ממשק בכל גרסה.
