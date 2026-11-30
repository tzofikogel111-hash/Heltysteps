package com.example.heltysteps;

import java.util.ArrayList;
import java.util.List;

/**
 * Model class representing Daily Meal Plan and Nutrition Options in Hebrew.
 */
public class MealPlan {

    private String title;
    private String mealType; // ארוחת בוקר, ארוחת צהריים, ארוחת ערב, נשנוש בריא
    private String dayCategory; // תפריט יומי
    private String calories;
    private String macros; // למשל: 12 גרם חלבון • 60 גרם פחמימות • 5 גרם שומן
    private String description;
    private boolean isSaved;

    public MealPlan() {
    }

    public MealPlan(String title, String mealType, String dayCategory, String calories, String macros, String description) {
        this.title = title;
        this.mealType = mealType;
        this.dayCategory = dayCategory;
        this.calories = calories;
        this.macros = macros;
        this.description = description;
        this.isSaved = false;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMealType() {
        return mealType;
    }

    public void setMealType(String mealType) {
        this.mealType = mealType;
    }

    public String getDayCategory() {
        return dayCategory;
    }

    public void setDayCategory(String dayCategory) {
        this.dayCategory = dayCategory;
    }

    public String getCalories() {
        return calories;
    }

    public void setCalories(String calories) {
        this.calories = calories;
    }

    public String getMacros() {
        return macros;
    }

    public void setMacros(String macros) {
        this.macros = macros;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isSaved() {
        return isSaved;
    }

    public void setSaved(boolean saved) {
        isSaved = saved;
    }

    /**
     * Returns a rich list of daily meal options in Hebrew.
     */
    public static List<MealPlan> getSampleMealPlans() {
        List<MealPlan> list = new ArrayList<>();

        // ארוחות בוקר (Breakfast Options)
        list.add(new MealPlan("דייסת שיבולת שועל עם פירות יער ודבש", "ארוחת בוקר", "תפריט יומי", "350 קלוריות", "12g חלבון • 60g פחמימות • 5g שומן", "שיבולת שועל מבושלת בחלב שקדים, מעוטרת באוכמניות, זרעי צ'יה וטפטוף דבש טבעי."));
        list.add(new MealPlan("טוסט אבוקדו וביצה על לחם מלא", "ארוחת בוקר", "תפריט יומי", "380 קלוריות", "16g חלבון • 30g פחמימות • 20g שומן", "לחם דגנים מלא קלוי עם אבוקדו מרוסק, ביצה עלומה ותבלינים."));
        list.add(new MealPlan("קערת יוגורט יווני עשירה בחלבון", "ארוחת בוקר", "תפריט יומי", "280 קלוריות", "22g חלבון • 25g פחמימות • 4g שומן", "יוגורט יווני טבעי בשילוב תותים טריים, שבבי שקדים וזרעי פשתן."));
        list.add(new MealPlan("חביתת תרד וגבינת פטה", "ארוחת בוקר", "תפריט יומי", "320 קלוריות", "20g חלבון • 6g פחמימות • 22g שומן", "3 ביצים מוקפצות עם תרד טרי, עגבניות שרי וגבינת פטה מפוררת."));

        // ארוחות צהריים (Lunch Options)
        list.add(new MealPlan("סלט חזה עוף בגריל", "ארוחת צהריים", "תפריט יומי", "420 קלוריות", "38g חלבון • 14g פחמימות • 22g שומן", "חסה פריכה, חזה עוף צלוי בגריל, גבינת פרמזן ורוטב שמן זית ולימון."));
        list.add(new MealPlan("קערת קינואה ושעועית שחורה", "ארוחת צהריים", "תפריט יומי", "450 קלוריות", "18g חלבון • 68g פחמימות • 12g שומן", "קינואה אוורירית, שעועית שחורה, תירס מתוק, אבוקדו ורוטב כוסברה וליים."));
        list.add(new MealPlan("טורטיה הודו וירקות עם חומוס", "ארוחת צהריים", "תפריט יומי", "390 קלוריות", "32g חלבון • 40g פחמימות • 10g שומן", "פרוסות חזה הודו דל שומן, מלפפון, פלפל וחומוס עטופים בטורטיה מקמח מלא."));
        list.add(new MealPlan("פילה סלמון צרוב עם בטטה אפויה", "ארוחת צהריים", "תפריט יומי", "490 קלוריות", "36g חלבון • 38g פחמימות • 20g שומן", "פילה סלמון עשיר באומגה 3 עם פלחי בטטה אפויים וברוקולי במאודים."));

        // ארוחות ערב (Dinner Options)
        list.add(new MealPlan("חזה עוף אפוי בלימון ועשבי תיבול", "ארוחת ערב", "תפריט יומי", "430 קלוריות", "42g חלבון • 12g פחמימות • 16g שומן", "חזה עוף עסיסי אפוי עם רוזמרין, שום, מיץ לימון ואספרגוס צלוי."));
        list.add(new MealPlan("מוקפץ בקר וברוקולי דל שומן", "ארוחת ערב", "תפריט יומי", "470 קלוריות", "35g חלבון • 28g פחמימות • 18g שומן", "נתחי בקר רזים מוקפצים עם פרחי ברוקולי, ג'ינג'ר וסויה, מוגש עם אורז מלא."));
        list.add(new MealPlan("תבשיל עדשים אדומות ואורז בסמטי", "ארוחת ערב", "תפריט יומי", "410 קלוריות", "19g חלבון • 65g פחמימות • 8g שומן", "תבשיל עדשים אדומות מזין בחלב קוקוס ותבלינים, מוגש עם אורז בסמטי."));

        // נשנושים בריאים (Snack Options)
        list.add(new MealPlan("פרוסות תפוח עץ עם חמאת בוטנים", "נשנוש בריא", "תפריט יומי", "200 קלוריות", "5g חלבון • 25g פחמימות • 10g שומן", "פלחי תפוח עץ פריך בליווי 2 כפות חמאת בוטנים טבעית."));
        list.add(new MealPlan("שייק חלבון ופירות יער", "נשנוש בריא", "תפריט יומי", "240 קלוריות", "25g חלבון • 22g פחמימות • 3g שומן", "אבקת חלבון איכותית מוכנה עם חלב שקדים, אוכמניות, תותים קפואים ותרד."));

        return list;
    }
}
