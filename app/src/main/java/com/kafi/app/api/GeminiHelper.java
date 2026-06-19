package com.kafi.app.api;

import com.kafi.app.model.LessonStep;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class GeminiHelper {
    private static final String TAG = "GeminiHelper";
    private final LocalLessonManager lessonManager;
    private final Map<String, Integer> lessonProgress = new HashMap<>();

    public interface GeminiCallback {
        void onSuccess(String response, String nativeResponse, String correction, String videoTitle, String videoUrl, boolean isLessonComplete);
        void onError(Throwable t);
    }

    public GeminiHelper(String nativeLang) {
        this.lessonManager = new LocalLessonManager(nativeLang);
    }

    public void startLesson(String levelTitle, String nativeLang, GeminiCallback callback) {
        lessonProgress.put(levelTitle, 0);
        List<LessonStep> steps = lessonManager.getLessonSteps(levelTitle, nativeLang);
        if (!steps.isEmpty()) {
            LessonStep first = steps.get(0);
            boolean isComplete = steps.size() == 1;
            callback.onSuccess(first.getEnglishText(), first.getNativeExplanation(), null, first.getVideoTitle(), first.getVideoUrl(), isComplete);
        }
    }

    public void generateResponse(String userText, String levelTitle, String nativeLang, boolean isAssistant, GeminiCallback callback) {
        if (isAssistant) {
            handleAssistantQuery(userText, nativeLang, callback);
            return;
        }

        int currentStep = lessonProgress.getOrDefault(levelTitle, 0);
        List<LessonStep> steps = lessonManager.getLessonSteps(levelTitle, nativeLang);
        
        if (currentStep + 1 < steps.size()) {
            currentStep++;
            lessonProgress.put(levelTitle, currentStep);
            LessonStep next = steps.get(currentStep);
            boolean isComplete = (currentStep + 1 == steps.size());
            callback.onSuccess(next.getEnglishText(), next.getNativeExplanation(), null, next.getVideoTitle(), next.getVideoUrl(), isComplete);
        } else {
            callback.onSuccess("Congratulations! You have completed this lesson. See you tomorrow!", 
                "बधाई हो! आपने यह पाठ पूरा कर लिया है। कल मिलते हैं!", null, null, null, true);
        }
    }

    private void handleAssistantQuery(String text, String lang, GeminiCallback callback) {
        String query = text.toLowerCase();
        if (query.contains("hello") || query.contains("hi")) {
            callback.onSuccess("Hello! I am your AI assistant. How can I help you with English today?", 
                lessonManager.getTranslation(lang, "assistant_hello"), null, null, null, false);
        } else if (query.contains("grammar") || query.contains("rules")) {
            callback.onSuccess("Grammar is the set of rules for English. I can help you with tenses, verbs, and more.", 
                lessonManager.getTranslation(lang, "assistant_grammar"), null, null, null, false);
        } else {
            callback.onSuccess("That is a great question! I am still learning, but you can try asking about greetings or basic grammar.", 
                lessonManager.getTranslation(lang, "assistant_fallback"), null, null, null, false);
        }
    }
}
