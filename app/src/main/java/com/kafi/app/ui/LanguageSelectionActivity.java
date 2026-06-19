package com.kafi.app.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.kafi.app.MainActivity;
import com.kafi.app.R;
import com.kafi.app.databinding.ActivityLanguageSelectionBinding;

public class LanguageSelectionActivity extends AppCompatActivity {
    private ActivityLanguageSelectionBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLanguageSelectionBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnContinue.setOnClickListener(v -> {
            String selectedLang = "en";
            if (binding.rbHindi.isChecked()) selectedLang = "hi";
            else if (binding.rbTelugu.isChecked()) selectedLang = "te";
            else if (binding.rbTamil.isChecked()) selectedLang = "ta";
            else if (binding.rbMalayalam.isChecked()) selectedLang = "ml";

            saveLanguage(selectedLang);
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }

    private void saveLanguage(String langCode) {
        SharedPreferences prefs = getSharedPreferences("KafiPrefs", MODE_PRIVATE);
        prefs.edit()
            .putString("native_lang", langCode)
            .putString("app_lang", langCode)
            .putString("teaching_lang", langCode)
            .apply();
        Toast.makeText(this, "Language set successfully!", Toast.LENGTH_SHORT).show();
    }
}
