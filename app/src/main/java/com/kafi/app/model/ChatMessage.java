package com.kafi.app.model;

public class ChatMessage {
    private String text;
    private boolean isUser;
    private String nativeText; // Translation or explanation in native language
    private String correction; // Optional grammar/pronunciation correction
    private String videoUrl;
    private String videoTitle;

    public ChatMessage(String text, boolean isUser) {
        this.text = text;
        this.isUser = isUser;
    }

    public ChatMessage(String text, String nativeText, boolean isUser) {
        this.text = text;
        this.nativeText = nativeText;
        this.isUser = isUser;
    }

    public ChatMessage(String text, String nativeText, boolean isUser, String videoTitle, String videoUrl) {
        this.text = text;
        this.nativeText = nativeText;
        this.isUser = isUser;
        this.videoTitle = videoTitle;
        this.videoUrl = videoUrl;
    }

    public String getText() { return text; }
    public String getNativeText() { return nativeText; }
    public boolean isUser() { return isUser; }
    public String getCorrection() { return correction; }
    public void setCorrection(String correction) { this.correction = correction; }
    public void setNativeText(String nativeText) { this.nativeText = nativeText; }
    
    public String getVideoUrl() { return videoUrl; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }
    public String getVideoTitle() { return videoTitle; }
    public void setVideoTitle(String videoTitle) { this.videoTitle = videoTitle; }
}
