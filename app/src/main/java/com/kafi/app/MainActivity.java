package com.kafi.app;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.kafi.app.databinding.ActivityMainBinding;
import com.kafi.app.db.DatabaseHelper;
import com.kafi.app.model.Level;
import com.kafi.app.ui.ChatActivity;
import com.kafi.app.ui.LanguageSelectionActivity;
import com.kafi.app.ui.LevelAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private List<Level> levels;
    private DatabaseHelper dbHelper;
    private LevelAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        dbHelper = new DatabaseHelper(this);
        
        String lang = getSharedPreferences("KafiPrefs", MODE_PRIVATE).getString("app_lang", null);
        if (lang == null) {
            lang = getSharedPreferences("KafiPrefs", MODE_PRIVATE).getString("native_lang", "en");
        }
        setLocale(lang);

        if (!isLanguageSelected()) {
            startActivity(new Intent(this, LanguageSelectionActivity.class));
            finish();
            return;
        }

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnSettings.setOnClickListener(v -> showSettingsDialog());

        setupLevels();
        setupRecyclerView();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshLevelsProgress();
    }

    private void refreshLevelsProgress() {
        Set<String> completedLevels = dbHelper.getCompletedLevels();
        for (int i = 0; i < levels.size(); i++) {
            Level level = levels.get(i);
            // ID "0" is AI Assistant, always unlocked
            if (level.getId().equals("0")) {
                level.setLocked(false);
                continue;
            }
            
            // Logic: A level is unlocked if it's Day 01 (ID "1") or if the previous level is completed
            if (level.getId().equals("1")) {
                level.setLocked(false);
            } else {
                int prevId = Integer.parseInt(level.getId()) - 1;
                level.setLocked(!completedLevels.contains(String.valueOf(prevId)));
            }
        }
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    private void showSettingsDialog() {
        android.view.View dialogView = getLayoutInflater().inflate(R.layout.dialog_settings, null);
        
        android.widget.AutoCompleteTextView spinnerApp = dialogView.findViewById(R.id.spinnerAppLang);
        android.widget.AutoCompleteTextView spinnerTeach = dialogView.findViewById(R.id.spinnerTeachingLang);

        String[] languages = {"English", "Hindi (हिन्दी)", "Tamil (தமிழ்)", "Telugu (తెలుగు)", "Malayalam (മലയാളം)"};
        String[] langCodes = {"en", "hi", "ta", "te", "ml"};

        android.widget.ArrayAdapter<String> adapterApp = new android.widget.ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, languages);
        spinnerApp.setAdapter(adapterApp);

        android.widget.ArrayAdapter<String> adapterTeach = new android.widget.ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, languages);
        spinnerTeach.setAdapter(adapterTeach);

        android.content.SharedPreferences prefs = getSharedPreferences("KafiPrefs", MODE_PRIVATE);
        String currentAppLang = prefs.getString("app_lang", "en");
        String currentTeachingLang = prefs.getString("teaching_lang", "en");

        // Set current selection text
        for (int i = 0; i < langCodes.length; i++) {
            if (langCodes[i].equals(currentAppLang)) {
                spinnerApp.setText(languages[i], false);
                break;
            }
        }

        for (int i = 0; i < langCodes.length; i++) {
            if (langCodes[i].equals(currentTeachingLang)) {
                spinnerTeach.setText(languages[i], false);
                break;
            }
        }

        androidx.appcompat.app.AlertDialog dialog = new androidx.appcompat.app.AlertDialog.Builder(this, R.style.Theme_Kafi)
                .setView(dialogView)
                .setPositiveButton("Save", (d, which) -> {
                    String selectedApp = spinnerApp.getText().toString();
                    String selectedTeach = spinnerTeach.getText().toString();

                    String newAppLang = "en";
                    String newTeachingLang = "en";

                    for (int i = 0; i < languages.length; i++) {
                        if (languages[i].equals(selectedApp)) {
                            newAppLang = langCodes[i];
                        }
                        if (languages[i].equals(selectedTeach)) {
                            newTeachingLang = langCodes[i];
                        }
                    }

                    prefs.edit()
                            .putString("app_lang", newAppLang)
                            .putString("teaching_lang", newTeachingLang)
                            .putString("native_lang", newTeachingLang) // compatibility
                            .apply();

                    if (!newAppLang.equals(currentAppLang)) {
                        setLocale(newAppLang);
                        recreate();
                    } else {
                        android.widget.Toast.makeText(this, "Preferences updated!", android.widget.Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .create();

        dialog.show();
        dialog.getButton(androidx.appcompat.app.AlertDialog.BUTTON_POSITIVE).setTextColor(getResources().getColor(R.color.neon_teal));
        dialog.getButton(androidx.appcompat.app.AlertDialog.BUTTON_NEGATIVE).setTextColor(getResources().getColor(R.color.white));
    }

    private void setLocale(String langCode) {
        java.util.Locale locale = new java.util.Locale(langCode);
        java.util.Locale.setDefault(locale);
        android.content.res.Configuration config = new android.content.res.Configuration();
        config.setLocale(locale);
        getResources().updateConfiguration(config, getResources().getDisplayMetrics());
    }

    private boolean isLanguageSelected() {
        return getSharedPreferences("KafiPrefs", MODE_PRIVATE).contains("native_lang");
    }

    private void setupLevels() {
        levels = new ArrayList<>();
        // AI Assistant
        levels.add(new Level("0", "AI Speaking Assistant", "Ask any doubt about English speaking", R.drawable.ic_kafi_character, false));
        
        // --- Phase 1: Beginner (Foundations) ---
        levels.add(new Level("1", "Day 01: English Alphabet & Vowels", "A–Z pronunciation + 5 vowel sounds", R.drawable.ic_book, false));
        levels.add(new Level("2", "Day 02: Basic Greetings & Farewells", "Hello, Good morning, Thank you...", R.drawable.ic_book, true));
        levels.add(new Level("3", "Day 03: Introducing Yourself", "My name is... I am from... I work as...", R.drawable.ic_book, true));
        levels.add(new Level("4", "Day 04: Phonics — Consonant Sounds", "B, C, D, F, G, H, J, K... sounds", R.drawable.ic_book, true));
        levels.add(new Level("5", "Day 05: Numbers, Days & Months", "1–100, Days of week, Months", R.drawable.ic_book, true));
        levels.add(new Level("6", "Day 06: Weekend Review + Speaking Practice", "Revise Week 1 + Watch English content", R.drawable.ic_book, true));
        levels.add(new Level("7", "Day 07: Colors, Shapes & Basic Adjectives", "Describing things around you", R.drawable.ic_book, true));
        
        // --- Phase 2: Everyday Vocabulary ---
        levels.add(new Level("8", "Day 08: Family & Relationships", "Mother, father, siblings, relatives...", R.drawable.ic_book, true));
        levels.add(new Level("9", "Day 09: Body Parts & Health", "Head, shoulders, doctor visits...", R.drawable.ic_book, true));
        levels.add(new Level("10", "Day 10: Food, Drinks & Ordering", "At a restaurant, tea stall, canteen", R.drawable.ic_book, true));
        levels.add(new Level("11", "Day 11: Telling the Time", "What time is it? Daily schedule", R.drawable.ic_book, true));
        levels.add(new Level("12", "Day 12: Directions & Places", "Turn left, go straight, near the...", R.drawable.ic_book, true));
        levels.add(new Level("13", "Day 13: Weekend: Vocabulary Consolidation", "Revise Week 2 + Watch English content", R.drawable.ic_book, true));
        levels.add(new Level("14", "Day 14: Clothes, Shopping & Money", "At a clothing shop, prices, bargaining", R.drawable.ic_book, true));
        
        // --- Phase 3: Speaking in Sentences ---
        levels.add(new Level("15", "Day 15: Action Verbs & Present Tense", "I eat, I run, She talks...", R.drawable.ic_book, true));
        levels.add(new Level("16", "Day 16: Questions — Who, What, Where, When, Why", "Forming and answering questions", R.drawable.ic_book, true));
        levels.add(new Level("17", "Day 17: Past Tense — Talking About Yesterday", "I went, I ate, She called...", R.drawable.ic_book, true));
        levels.add(new Level("18", "Day 18: Telephone Conversations", "Calling, answering, leaving a message", R.drawable.ic_book, true));
        levels.add(new Level("19", "Day 19: Expressing Likes, Dislikes & Opinions", "I love, I hate, I think, In my opinion...", R.drawable.ic_book, true));
        levels.add(new Level("20", "Day 20: Weekend: Conversation Marathon", "Full conversation practice + Series", R.drawable.ic_book, true));
        levels.add(new Level("21", "Day 21: Future Tense — Plans & Predictions", "I will, I am going to...", R.drawable.ic_book, true));
        
        // --- Phase 4: Real-World English ---
        levels.add(new Level("22", "Day 22: At the Office / Workplace", "Job titles, meetings, email phrases", R.drawable.ic_book, true));
        levels.add(new Level("23", "Day 23: Travel & Transport", "Bus, train, auto, flights, booking", R.drawable.ic_book, true));
        levels.add(new Level("24", "Day 24: Describing People & Emotions", "Tall, kind, angry... feelings and character", R.drawable.ic_book, true));
        levels.add(new Level("25", "Day 25: Polite Requests & Apologies", "Could you, Would you mind, I'm sorry...", R.drawable.ic_book, true));
        levels.add(new Level("26", "Day 26: Medical & Emergency English", "Doctor visit, emergency phrases", R.drawable.ic_book, true));
        levels.add(new Level("27", "Day 27: Weekend: Fluency Push", "Long conversations + Weekend Series finale", R.drawable.ic_book, true));
        levels.add(new Level("28", "Day 28: Storytelling — Talking About Events", "Connecting sentences, telling a story", R.drawable.ic_book, true));
        levels.add(new Level("29", "Day 29: Job Interviews & Formal English", "Tell me about yourself, strengths, goals", R.drawable.ic_book, true));
        levels.add(new Level("30", "Day 30: 🎓 Graduation Day — Full Review & Test", "Celebrate! You've come from beginner to moderate", R.drawable.ic_book, true));
    }

    private void setupRecyclerView() {
        binding.recyclerLevels.setLayoutManager(new LinearLayoutManager(this));
        adapter = new LevelAdapter(levels, level -> startChat(level));
        binding.recyclerLevels.setAdapter(adapter);
        
        binding.btnStartNow.setOnClickListener(v -> {
             for (Level l : levels) {
                 if (!l.getId().equals("0") && !l.isLocked()) {
                     startChat(l);
                     return;
                 }
             }
        });
    }

    private void startChat(Level level) {
        Intent intent = new Intent(this, ChatActivity.class);
        intent.putExtra("LEVEL_ID", level.getId());
        intent.putExtra("LEVEL_TITLE", level.getTitle());
        intent.putExtra("IS_ASSISTANT", level.getId().equals("0"));
        startActivity(intent);
    }
}