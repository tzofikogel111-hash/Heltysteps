package com.example.heltysteps;

import com.google.ai.client.generativeai.GenerativeModel;
import com.google.ai.client.generativeai.java.GenerativeModelFutures;
import com.google.ai.client.generativeai.type.Content;
import com.google.ai.client.generativeai.type.GenerateContentResponse;
import com.google.common.util.concurrent.ListenableFuture;

import java.util.concurrent.TimeUnit;

/**
 * AI Logic Assistant class providing intelligent answers
 * for replacing exercises or substituting foods in the diet using Gemini AI.
 */
public class AiAssistant {

    private static final String GEMINI_API_KEY = "AIzaSyCO35JhStYWNWKjpWpQAiuGbwNFHufEKUk";
    private static final String MODEL_NAME = "gemini-1.5-flash";

    public static String getAiResponse(String query) {
        if (query == null || query.trim().isEmpty()) {
            return "שלום! אני עוזר ה-AI של HeltySteps. שאל אותי במה להחליף תרגיל כושר או מאכל מהתפריט!";
        }

        try {
            GenerativeModel gm = new GenerativeModel(MODEL_NAME, GEMINI_API_KEY);
            GenerativeModelFutures model = GenerativeModelFutures.from(gm);

            String prompt = "You are a fitness and nutrition AI assistant for HeltySteps app. Answer user question concisely in Hebrew or English: " + query;
            Content content = new Content.Builder().addText(prompt).build();

            ListenableFuture<GenerateContentResponse> responseFuture = model.generateContent(content);
            GenerateContentResponse response = responseFuture.get(6, TimeUnit.SECONDS);
            if (response != null && response.getText() != null) {
                return "🤖 **Gemini AI:**\n\n" + response.getText().trim();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Fallback response if API fails or offline
        String q = query.toLowerCase();
        if (q.contains("עוף") || q.contains("חזה עוף") || q.contains("chicken")) {
            return "🤖 **תחליפים מומלצים לחזה עוף:**\n\n" +
                   "• **דג סלמון / טונה:** עשיר בחלבון ואומגה 3.\n" +
                   "• **חזה הודו:** דל שומן ועשיר בחלבון (כ-30g חלבון ל-100g).\n" +
                   "• **טופו / סויה:** תחליף טבעוני עשיר בחלבון.\n" +
                   "• **עדשים אדומות:** פחמימה מורכבת עם חלבון צמחי.";
        }
        if (q.contains("יוגורט") || q.contains("חלב") || q.contains("yogurt") || q.contains("milk")) {
            return "🤖 **תחליפים מומלצים ליוגורט / מוצרי חלב:**\n\n" +
                   "• **יוגורט סויה מועשר בחלבון:** דל לקטוז ומצוין לדיאטה.\n" +
                   "• **גבינת קוטג' 3%:** עשירה בחלבון איכותי.\n" +
                   "• **חלב שקדים ללא סוכר:** דל קלוריות (כ-30 קלוריות לכוס).";
        }
        if (q.contains("שיבולת שועל") || q.contains("oats") || q.contains("דייסה")) {
            return "🤖 **תחליפים מומלצים לשיבולת שועל:**\n\n" +
                   "• **קינואה מבושלת:** פחמימה מורכבת עשירה בחלבון.\n" +
                   "• **זרעי צ'יה שרויים במים/חלב שקדים:** עשירים בסיבים תזונתיים.\n" +
                   "• **כוסמת ירוקה:** דגנים מלאים ללא גלוטן.";
        }
        if (q.contains("אבוקדו") || q.contains("avocado") || q.contains("שומן")) {
            return "🤖 **תחליפי שומן בריא לאבוקדו:**\n\n" +
                   "• **טחינה גולמית (1 כף):** עשירה בברזל וסידן.\n" +
                   "• **שקדים ואגוזי מלך (10-12 יח'):** מזין ושומר על שובע.\n" +
                   "• **שמן זית כתית מעולה:** כפית אחת לסלט.";
        }
        if (q.contains("שכיבות שמיכה") || q.contains("push up") || q.contains("pushup")) {
            return "🤖 **תחליפים מומלצים לשכיבות שמיכה (Push-ups):**\n\n" +
                   "• **למתחילים:** שכיבות שמיכה על הברכיים או כנגד קיר.\n" +
                   "• **למתקדמים:** לחיצת חזה עם משקוליות יד (Dumbbell Bench Press).\n" +
                   "• **תרגיל חלופי:** מקבילים (Dips) לחיזוק החזה והיד האחורית.";
        }
        if (q.contains("סקווט") || q.contains("סקוואט") || q.contains("squat") || q.contains("ברכיים")) {
            return "🤖 **תחליפים מומלצים לסקוואטים (Squats):**\n\n" +
                   "• אם יש עומס על הברכיים: **מכרעים נייחים (Static Lunges)** או **גשר ישבן (Glute Bridge)**.\n" +
                   "• **תרגיל מכונה:** לחיצת רגליים במכונה (Leg Press).\n" +
                   "• **תרגיל ללא משקל:** פסיעות על מדרגה (Step-ups).";
        }
        if (q.contains("פלאנק") || q.contains("בטן") || q.contains("plank") || q.contains("core")) {
            return "🤖 **תחליפים מומלצים לתרגיל פלאנק (Plank):**\n\n" +
                   "• **Deadbug (חרק מת):** לחיזוק הליבה ללא עומס על הגב התחתון.\n" +
                   "• **Bicycle Crunches (אופניים):** עבודה על האלכסונים.\n" +
                   "• **Bird Dog:** לחיזוק היציבה והגב.";
        }

        return "🤖 **עוזר ה-AI של HeltySteps:**\n\n" +
               "אני כאן לעזור לך להחליף תרגילי כושר או מאכלים בתפריט!\n" +
               "• נסה לשאול: *\"במה להחליף חזה עוף?\"*\n" +
               "• נסה לשאול: *\"במה להחליף סקוואט?\"*\n" +
               "• נסה לשאול: *\"מה תחליף לשיבולת שועל?\"*";
    }

    /**
     * Asks Gemini AI for a new alternative exercise to replace the original one.
     */
    public static Exercise getAiReplacementExercise(Exercise original) {
        try {
            GenerativeModel gm = new GenerativeModel(MODEL_NAME, GEMINI_API_KEY);
            GenerativeModelFutures model = GenerativeModelFutures.from(gm);

            String prompt = "Suggest a fitness exercise alternative to replace '" + original.getName() +
                            "' (Category: " + original.getCategory() + ", Difficulty: " + original.getDifficulty() + "). " +
                            "Provide the response strictly in the following pipe-separated format with no markdown or extra text: " +
                            "Name | Category | Duration | Calories | Difficulty | Description. " +
                            "Example: Dumbbell Bench Press | Strength | 3 sets x 12 reps | 60 kcal | Intermediate | Chest press with dumbbells.";

            Content content = new Content.Builder().addText(prompt).build();
            ListenableFuture<GenerateContentResponse> responseFuture = model.generateContent(content);
            GenerateContentResponse response = responseFuture.get(6, TimeUnit.SECONDS);

            if (response != null && response.getText() != null) {
                String text = response.getText().trim();
                String[] parts = text.split("\\|");
                if (parts.length >= 6) {
                    return new Exercise(
                        parts[0].trim().replace("*", ""),
                        parts[1].trim().replace("*", ""),
                        parts[2].trim().replace("*", ""),
                        parts[3].trim().replace("*", ""),
                        parts[4].trim().replace("*", ""),
                        "🤖 Gemini AI: " + parts[5].trim().replace("*", "")
                    );
                } else {
                    return new Exercise(
                        "Gemini " + original.getName() + " Alt",
                        original.getCategory(),
                        "3 sets x 12 reps",
                        "60 kcal",
                        "Intermediate",
                        "🤖 Gemini AI Suggestion: " + text.replace("\n", " ")
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Fallback rule-based replacement if Gemini API fails, times out, or offline
        return getFallbackAiReplacement(original);
    }

    private static Exercise getFallbackAiReplacement(Exercise original) {
        String name = original.getName() != null ? original.getName().toLowerCase() : "";
        String category = original.getCategory() != null ? original.getCategory() : "Strength";

        if (name.contains("push-up") || name.contains("pushup") || name.contains("שכיבות שמיכה")) {
            return new Exercise("Dumbbell Bench Press", "Strength", "3 sets x 12 reps", "60 kcal", "Intermediate", "🤖 AI Replacement: Chest press with dumbbells for targeted muscle growth.");
        } else if (name.contains("squat") || name.contains("סקוואט")) {
            return new Exercise("Leg Press", "Strength", "3 sets x 15 reps", "80 kcal", "Beginner", "🤖 AI Replacement: Machine leg press for safe quad and glute training.");
        } else if (name.contains("plank") || name.contains("פלאנק")) {
            return new Exercise("Deadbug", "Core", "3 sets x 45 secs", "45 kcal", "Beginner", "🤖 AI Replacement: Core exercise protecting the lower back.");
        } else if (name.contains("jumping jack") || name.contains("קפיצה")) {
            return new Exercise("Stationary Cycling", "Cardio", "15 mins", "130 kcal", "Beginner", "🤖 AI Replacement: Low-impact aerobic cycling for health.");
        } else if (name.contains("running") || name.contains("ריצה")) {
            return new Exercise("Elliptical Trainer", "Cardio", "20 mins", "180 kcal", "Beginner", "🤖 AI Replacement: Joint-friendly cardio alternative.");
        } else {
            return new Exercise("AI Custom Workout (" + original.getName() + " Alt)", category, "3 sets x 12 reps", "60 kcal", "Intermediate", "🤖 AI Replacement: Customized alternative exercise tailored for your goals.");
        }
    }
}
