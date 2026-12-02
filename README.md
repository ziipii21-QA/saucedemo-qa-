# SauceDemo QA – מטלת בית

אוטומציית בדיקות לאתר https://www.saucedemo.com בשפת Java, עם Selenium ו-TestNG.

## דרישות מקדימות
- Java 17 ומעלה
- Maven
- דפדפן Google Chrome (את ChromeDriver מוריד Selenium Manager באופן אוטומטי)

## הרצה
```bash
mvn test                    # עם חלון דפדפן
mvn test -Dheadless=true    # במצב Headless, ללא חלון
```
או ב-IntelliJ: קליק ימני על `testng.xml` ← Run.

## מבנה הפרויקט
```
├── STD.md                     # משימה 1 – מסמך STD למסך ההתחברות
├── CODE_REVIEW.md             # משימה 5 – הבעיות שנמצאו ב-OldTest
├── REPORT_AI.md               # משימה 5 – דוח שימוש בכלי AI
├── testng.xml                 # הגדרת ההרצה: בדיקות יחידה + בדיקות UI
└── src/test/java/com/saucedemo/
    ├── base/BaseTest.java     # פתיחת דפדפן (@BeforeMethod) וסגירתו (@AfterMethod), תמיכה ב-Headless
    ├── models/Product.java    # מוצר: שם + מחיר (BigDecimal)
    ├── pages/                 # Page Objects
    │   ├── LoginPage.java
    │   ├── InventoryPage.java
    │   ├── CartPage.java
    │   └── CheckoutPage.java
    ├── utils/
    │   ├── SortUtils.java     # isSorted – בדיקה אם רשימת מחירים ממוינת
    │   └── PriceUtils.java    # המרת "$29.99" ל-BigDecimal
    └── tests/
        ├── LoginTest.java     # משימה 2 – התחברות תקינה, סיסמה שגויה, משתמש חסום
        ├── SortUtilsTest.java # משימה 3 – בדיקות יחידה, ללא דפדפן
        ├── SortTest.java      # משימה 3 – מיון לפי מחיר (lohi / hilo)
        ├── PurchaseTest.java  # משימה 4 – רכישה מקצה לקצה של המוצר הזול ביותר
        └── ReviewedTest.java  # משימה 5 – הגרסה המתוקנת של OldTest
```

## סטטוס
- [x] משימה 1 – מסמך STD
- [x] משימה 2 – תשתית ובדיקות התחברות
- [x] משימה 3 – מיון ובדיקות יחידה ל-`isSorted`
- [x] משימה 4 – רכישה מקצה לקצה (אימות Total = Item total + Tax באמצעות BigDecimal)
- [x] משימה 5 – סקירת קוד, ReviewedTest ודוח שימוש ב-AI

כל 15 הבדיקות עוברות.

## הערות
- המוצר הזול ביותר נמצא על ידי הקוד בזמן הריצה, מתוך המחירים שנקראים מהעמוד, ואינו מוגדר מראש.
- סכומי כסף נשמרים כ-`BigDecimal` ומושווים עם `compareTo`, כדי למנוע טעויות דיוק של מספרים עשרוניים.
