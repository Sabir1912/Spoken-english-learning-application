package com.kafi.app.ui;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.speech.RecognitionListener;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import com.kafi.app.api.GeminiHelper;
import com.kafi.app.databinding.ActivityChatBinding;
import com.kafi.app.db.DatabaseHelper;
import com.kafi.app.model.ChatMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import androidx.recyclerview.widget.LinearLayoutManager;

public class ChatActivity extends AppCompatActivity {
    private ActivityChatBinding binding;
    private SpeechRecognizer speechRecognizer;
    private TextToSpeech tts;
    private GeminiHelper gemini;
    private DatabaseHelper dbHelper;
    private static final int REQUEST_RECORD_AUDIO_PERMISSION = 200;
    private List<ChatMessage> messages;
    private MessageAdapter adapter;

    private boolean isAssistant;
    private String levelId;
    private String nativeLang;
    private String pendingNativeText = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityChatBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new DatabaseHelper(this);
        nativeLang = getSharedPreferences("KafiPrefs", MODE_PRIVATE).getString("teaching_lang", null);
        if (nativeLang == null) {
            nativeLang = getSharedPreferences("KafiPrefs", MODE_PRIVATE).getString("native_lang", "hi");
        }
        gemini = new GeminiHelper(nativeLang);
        
        setupChatList();
        setupSpeech();
        setupTTS();

        binding.btnBack.setOnClickListener(v -> finish());
        binding.fabMic.setOnClickListener(v -> startListening());
        binding.btnSend.setOnClickListener(v -> sendMessage());
        binding.editMessage.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_SEND) {
                sendMessage();
                return true;
            }
            return false;
        });

        levelId = getIntent().getStringExtra("LEVEL_ID");
        String levelTitle = getIntent().getStringExtra("LEVEL_TITLE");
        isAssistant = getIntent().getBooleanExtra("IS_ASSISTANT", false);
        
        if (levelTitle != null) {
            binding.chatLevelTitle.setText(levelTitle);
        }
        
        if (isAssistant) {
            binding.textTip.setText("Ask me any doubt about English!");
        } else {
            startLesson(levelTitle);
        }
    }

    private void startLesson(String title) {
        binding.textTip.setText("Kafi is starting the lesson...");
        gemini.startLesson(title, nativeLang, new GeminiHelper.GeminiCallback() {
            @Override
            public void onSuccess(String response, String nativeResponse, String correction, String videoTitle, String videoUrl, boolean isLessonComplete) {
                ChatMessage aiMessage = new ChatMessage(response, nativeResponse, false, videoTitle, videoUrl);
                addMessage(aiMessage);
                if (isLessonComplete && levelId != null) {
                    dbHelper.markLevelCompleted(levelId);
                }
                runOnUiThread(() -> binding.textTip.setText("Tap to Speak or Type"));
            }

            @Override
            public void onError(Throwable t) {
                runOnUiThread(() -> {
                    binding.textTip.setText("Tap to Speak or Type");
                    Toast.makeText(ChatActivity.this, "AI Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    private void setupChatList() {
        messages = new ArrayList<>();
        adapter = new MessageAdapter(messages, (text, nativeText) -> speakBilingual(text, nativeText));
        binding.recyclerMessages.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerMessages.setAdapter(adapter);
    }

    private void setupSpeech() {
        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(this);
        speechRecognizer.setRecognitionListener(new RecognitionListener() {
            @Override
            public void onReadyForSpeech(Bundle params) {
                binding.textTip.setText("Listening...");
                binding.lottieVoiceWave.setVisibility(View.VISIBLE);
            }

            @Override
            public void onResults(Bundle results) {
                ArrayList<String> matches = results.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION);
                if (matches != null && !matches.isEmpty()) {
                    String userText = matches.get(0);
                    addMessage(new ChatMessage(userText, true));
                    processUserInput(userText);
                }
                stopListeningUI();
            }

            @Override
            public void onEndOfSpeech() { stopListeningUI(); }

            @Override
            public void onError(int error) { 
                stopListeningUI();
                Log.e("ChatActivity", "Speech Error: " + error);
            }

            @Override public void onBeginningOfSpeech() {}
            @Override public void onRmsChanged(float rmsdB) {}
            @Override public void onBufferReceived(byte[] buffer) {}
            @Override public void onPartialResults(Bundle partialResults) {}
            @Override public void onEvent(int eventType, Bundle params) {}
        });
    }

    private void addMessage(ChatMessage message) {
        runOnUiThread(() -> {
            messages.add(message);
            adapter.notifyItemInserted(messages.size() - 1);
            binding.recyclerMessages.smoothScrollToPosition(messages.size() - 1);
        });
    }

    private void setupTTS() {
        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(Locale.US);
                tts.setOnUtteranceProgressListener(new android.speech.tts.UtteranceProgressListener() {
                    @Override
                    public void onStart(String utteranceId) {
                        Log.d("ChatActivity", "TTS started: " + utteranceId);
                    }

                    @Override
                    public void onDone(String utteranceId) {
                        Log.d("ChatActivity", "TTS done: " + utteranceId);
                        if ("eng".equals(utteranceId) && pendingNativeText != null && !pendingNativeText.isEmpty()) {
                            runOnUiThread(() -> {
                                Locale nativeLoc = getNativeLocale(nativeLang);
                                int result = tts.setLanguage(nativeLoc);
                                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                                    Log.e("ChatActivity", "Native language not supported: " + nativeLang);
                                }
                                tts.speak(pendingNativeText, TextToSpeech.QUEUE_FLUSH, null, "nat");
                                pendingNativeText = null;
                            });
                        }
                    }

                    @Override
                    public void onError(String utteranceId) {
                        Log.e("ChatActivity", "TTS error: " + utteranceId);
                    }
                });
            }
        });
    }

    private void startListening() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.RECORD_AUDIO}, REQUEST_RECORD_AUDIO_PERMISSION);
            return;
        }
        Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, isAssistant ? getNativeLocale(nativeLang) : Locale.US);
        speechRecognizer.startListening(intent);
    }

    private void stopListeningUI() {
        binding.lottieVoiceWave.setVisibility(View.GONE);
        binding.textTip.setText("Tap to Speak");
    }

    private void processUserInput(String text) {
        binding.textTip.setText("Kafi is thinking...");
        gemini.generateResponse(text, binding.chatLevelTitle.getText().toString(), nativeLang, isAssistant, new GeminiHelper.GeminiCallback() {
            @Override
            public void onSuccess(String response, String nativeResponse, String correction, String videoTitle, String videoUrl, boolean isLessonComplete) {
                ChatMessage aiMessage = new ChatMessage(response, nativeResponse, false, videoTitle, videoUrl);
                aiMessage.setCorrection(correction);
                addMessage(aiMessage);
                
                if (isLessonComplete && levelId != null && !isAssistant) {
                    dbHelper.markLevelCompleted(levelId);
                }
                
                speakBilingual(response, nativeResponse);
                runOnUiThread(() -> binding.textTip.setText(isAssistant ? "Ask another doubt" : "Tap to Speak or Type"));
            }

            @Override
            public void onError(Throwable t) {
                runOnUiThread(() -> {
                    binding.textTip.setText("Tap to Speak");
                    Toast.makeText(ChatActivity.this, "AI Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    private void speakBilingual(String engText, String natText) {
        if (engText != null && !engText.isEmpty()) {
            if (natText != null && !natText.isEmpty()) {
                String connector = getNativeConnector(nativeLang);
                // Prepend connector if not already present
                if (!natText.startsWith(connector.trim())) {
                    pendingNativeText = connector + natText;
                } else {
                    pendingNativeText = natText;
                }
            } else {
                pendingNativeText = null;
            }
            tts.setLanguage(Locale.US);
            tts.speak(engText, TextToSpeech.QUEUE_FLUSH, null, "eng");
        } else if (natText != null && !natText.isEmpty()) {
            tts.setLanguage(getNativeLocale(nativeLang));
            tts.speak(natText, TextToSpeech.QUEUE_FLUSH, null, "nat");
            pendingNativeText = null;
        }
    }

    private Locale getNativeLocale(String langCode) {
        if (langCode == null) return Locale.US;
        switch (langCode) {
            case "hi": return new Locale("hi", "IN");
            case "ta": return new Locale("ta", "IN");
            case "te": return new Locale("te", "IN");
            case "ml": return new Locale("ml", "IN");
            case "en": return Locale.US;
            default: return new Locale(langCode);
        }
    }

    private String getNativeConnector(String langCode) {
        if (langCode == null) return ", ";
        switch (langCode) {
            case "hi": return ", यानी, ";
            case "ta": return ", அதாவது, ";
            case "te": return ", అంటే, ";
            case "ml": return ", എന്ന് വെച്ചാൽ, ";
            default: return ", which means, ";
        }
    }

    private void sendMessage() {
        String text = binding.editMessage.getText().toString().trim();
        if (!text.isEmpty()) {
            addMessage(new ChatMessage(text, true));
            binding.editMessage.setText("");
            processUserInput(text);
        }
    }

    @Override
    protected void onDestroy() {
        if (speechRecognizer != null) speechRecognizer.destroy();
        if (tts != null) tts.shutdown();
        super.onDestroy();
    }
}
