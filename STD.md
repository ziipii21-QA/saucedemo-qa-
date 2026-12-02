# STD – מסך התחברות (Login)

## 1. כללי
| | |
|---|---|
| **מערכת** | SauceDemo – https://www.saucedemo.com |
| **מסך** | Login |
| **מטרה** | אימות שמסך ההתחברות מאפשר כניסה למשתמשים מורשים בלבד, מציג הודעות שגיאה נכונות וחוסם משתמשים חסומים |



## 2. נתוני בדיקה
| נתון | ערך |
|---|---|
| משתמש רגיל | `standard_user` |
| משתמש חסום | `locked_out_user` |
| סיסמה (לכולם) | `secret_sauce` |

## 3. מקרי בדיקה

| מזהה  | שם הבדיקה | תנאים מקדימים                       | צעדים | תוצאה צפויה                                                                                             | עדיפות | אוטומציה |
|-------|---|-------------------------------------|---|---------------------------------------------------------------------------------------------------------|---|---|
| TC-01 | התחברות תקינה | מסך Login פתוח                      | 1. הזן `standard_user`<br>2. הזן `secret_sauce`<br>3. לחץ Login | מעבר לעמוד `inventory.html`, כותרת "Products" מוצגת                                                     | גבוהה | ✅ `LoginTest.validLogin_navigatesToInventory` |
| TC-02 | סיסמה שגויה | מסך Login פתוח                      | 1. הזן `standard_user`<br>2. הזן `wrong_password`<br>3. לחץ Login | הודעה: "Epic sadface: Username and password do not match any user in this service". נשארים במסך Login   | גבוהה | ✅ `LoginTest.wrongPassword_showsError` |
| TC-03 | משתמש חסום | מסך Login פתוח                      | 1. הזן `locked_out_user`<br>2. הזן `secret_sauce`<br>3. לחץ Login | הודעה: "Epic sadface: Sorry, this user has been locked out.". אין מעבר לעמוד המוצרים                    | גבוהה | ✅ `LoginTest.lockedOutUser_showsLockedError` |
| TC-04 | משתמש לא קיים | מסך Login פתוח                      | 1. הזן `no_such_user`<br>2. הזן `secret_sauce`<br>3. לחץ Login | הודעת אי-התאמה (כמו TC-02)                                                                              | גבוהה | – |
| TC-05 | שם משתמש ריק | מסך Login פתוח                      | 1. השאר שם משתמש ריק<br>2. הזן `secret_sauce`<br>3. לחץ Login | הודעה: "Epic sadface: Username is required"                                                             | גבוהה | – |
| TC-06 | סיסמה ריקה | מסך Login פתוח                      | 1. הזן `standard_user`<br>2. השאר סיסמה ריקה<br>3. לחץ Login | הודעה: "Epic sadface: Password is required"                                                             | גבוהה | – |
| TC-07 | שני השדות ריקים | מסך Login פתוח                      | 1. לחץ Login בלי להזין דבר | הודעה: "Epic sadface: Username is required" (שם המשתמש נבדק ראשון)                                      | בינונית | – |
| TC-08 | רגישות לאותיות גדולות/קטנות | מסך Login פתוח                      | 1. הזן `Standard_User`<br>2. הזן `secret_sauce`<br>3. לחץ Login | הודעת אי-התאמה; אין התחברות                                                                             | בינונית | – |
| TC-09 | רווחים לפני/אחרי שם המשתמש | מסך Login פתוח                      | 1. הזן `" standard_user "`<br>2. הזן `secret_sauce`<br>3. לחץ Login | הודעת אי-התאמה; אין התחברות                                                                             | נמוכה | – |
| TC-10 | התחברות עם מקש Enter | מסך Login פתוח                      | 1. הזן פרטים תקינים<br>2. לחץ Enter בשדה הסיסמה | התחברות מוצלחת כמו TC-01                                                                                | בינונית | – |
| TC-11 | סגירת הודעת שגיאה | הודעת שגיאה מוצגת (למשל אחרי TC-02) | 1. לחץ על כפתור ה-X בהודעה | ההודעה וסימוני השגיאה האדומים בשדות נעלמים                                                              | נמוכה | – |
| TC-12 | סימון שדות בשגיאה | מסך Login פתוח                      | 1. בצע TC-02 | שני השדות מסומנים בצבע אדום עם אייקון X                                                                 | נמוכה | – |
| TC-13 | גישה ישירה לעמוד מוגן בלי התחברות | דפדפן ללא התחברות                   | 1. גלוש ישירות ל-`https://www.saucedemo.com/inventory.html` | חזרה למסך Login עם הודעה: "Epic sadface: You can only access '/inventory.html' when you are logged in." | גבוהה | – |
| TC-14 | התנתקות | משתמש מחובר                         | 1. פתח את התפריט (☰)<br>2. לחץ Logout | חזרה למסך Login עם שדות ריקים                                                                           | גבוהה | – |
| TC-15 | כפתור Back אחרי התנתקות | בוצע TC-14                          | 1. לחץ Back בדפדפן | אין חזרה לעמוד המוצרים; מוצגת הודעה שנדרשת התחברות:Epic sadface: You can only access '/inventory.html' when you are logged in.                                                     | בינונית | – |

## 4. הערות
- בדיקות TC-01 עד TC-03 ממומשות באוטומציה ב-`src/test/java/com/saucedemo/tests/LoginTest.java`.
- טקסטי הודעות השגיאה נלקחו מהאתר כפי שהם מוצגים בפועל.