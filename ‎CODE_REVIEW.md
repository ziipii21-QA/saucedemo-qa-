# Code Review – OldTest (משימה 5)

הקוד המתוקן: `src/test/java/com/saucedemo/tests/ReviewedTest.java`

| # | בעיה ב-OldTest | למה זו בעיה | חומרה | תוקן ב-ReviewedTest |
|---|---|---|---|---|
| 1 | `static WebDriver driver = new ChromeDriver()` | הדפדפן נפתח בטעינת המחלקה ולא נסגר (אין `quit`); בדיקות חולקות דפדפן אחד | בינונית | ✅ ירושה מ-BaseTest (`@BeforeMethod` / `@AfterMethod`) |
| 2 | XPath מוחלט לשדה שם המשתמש | נשבר בכל שינוי קטן במבנה הדף; קיים `id="user-name"` יציב | בינונית | ✅ `By.id("user-name")` |
| 3 | `Thread.sleep(5000)` | המתנה קבועה: איטית כשהדף מהיר, נכשלת כשהדף איטי | בינונית | ✅ `WebDriverWait` לתנאי |
| 4 | קריאת המחירים **לפני** בחירת המיון | בודק את הסדר הישן; סיכון ל-`StaleElementReferenceException` | חמורה | ✅ קריאה אחרי המיון |
| 5 | `compareTo` על מחרוזות | השוואה לקסיקוגרפית: `"$9.99"` > `"$29.99"` | חמורה | ✅ המרה למספרים |
| 6 | השוואה רק של ראשון מול אחרון | `[1, 50, 3, 99]` ייחשב "ממוין" | חמורה | ✅ `SortUtils.isSorted` על כל הרשימה |
| 7 | `Assert.assertTrue(true)` + `catch` שבולע כל חריגה | **הבדיקה לעולם לא נכשלת** (false positive) | קריטית | ✅ assert אמיתי, הוסר ה-try/catch |
| 8 | `println` במקום assert, שם `test1`, `throws Exception` מיותר | תוצאה לא נבדקת, שם לא מתאר את הבדיקה | נמוכה | ✅ שם תיאורי, assert עם הודעה |