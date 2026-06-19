package com.kafi.app.model;

public class LessonStep {
    private final String englishText;
    private final String nativeExplanation;
    private final boolean requiresResponse;
    private String videoTitle;
    private String videoUrl;

    public LessonStep(String englishText, String nativeExplanation, boolean requiresResponse) {
        this.englishText = englishText;
        this.nativeExplanation = nativeExplanation;
        this.requiresResponse = requiresResponse;
    }

    public LessonStep(String englishText, String nativeExplanation, boolean requiresResponse, String videoTitle, String videoUrl) {
        this.englishText = englishText;
        this.nativeExplanation = nativeExplanation;
        this.requiresResponse = requiresResponse;
        this.videoTitle = videoTitle;
        this.videoUrl = videoUrl;
    }

    public String getEnglishText() {
        return englishText;
    }

    public String getNativeExplanation() {
        return nativeExplanation;
    }

    public boolean isRequiresResponse() {
        return requiresResponse;
    }

    public String getVideoTitle() {
        return videoTitle;
    }

    public String getVideoUrl() {
        return videoUrl;
    }
}
