# Kafi — Spoken English Learning App

Kafi is a native Android application designed to help users learn and practice spoken English effectively. By utilizing a structured **30-day curriculum**, real-time **Speech-to-Text (STT)** and **Text-to-Speech (TTS)** interactions, local database progress tracking, and localization in multiple languages, Kafi creates an engaging, interactive tutor-like experience right on your phone.

---

## 🌟 Key Features

- **Interactive 30-Day Curriculum**: Features a structured, step-by-step syllabus starting with foundational sounds/greetings and advancing to complex workplace scenarios, job interviews, and real-world dialogue practice.
- **Multilingual Support**: Tailored translations and explanations are available in 5 native languages to help users transition seamlessly to English:
  - Hindi (हिन्दी)
  - Tamil (தமிழ்)
  - Telugu (తెలుగు)
  - Malayalam (മലയാളം)
  - Bengali (বাংলা)
- **Voice-Interactive Chatbot**:
  - **Speech-to-Text (STT)**: Users tap to speak, reinforcing active pronunciation and conversational practice.
  - **Text-to-Speech (TTS)**: The app reads English lessons and responses aloud to train the user's listening comprehension.
- **Progress Tracking & SQLite Storage**: Tracks daily lesson progress offline using a local SQLite database (`DatabaseHelper`). Future days unlock sequentially as previous ones are completed.
- **Gemini API Integration Ready**: Structured with standard Retrofit classes (`GeminiApiService` and `GeminiHelper`) to easily connect to the Google Gemini LLM API and enable open-ended AI conversational practice.
- **Interactive Web Curriculum Preview**: Includes `30_day_spoken_english_plan.html` in the root folder, providing an interactive, beautiful HTML-based curriculum viewer with week-by-week filters and recommendations.

---

## 📂 Project Structure

```
├── app/                             # Android application module
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/kafi/app/
│   │   │   │   ├── api/             # LocalLessonManager, Gemini API services & helpers
│   │   │   │   ├── db/              # SQLite DB helper for level/lesson progress
│   │   │   │   ├── model/           # Data models (ChatMessage, Level, GeminiRequest/Response)
│   │   │   │   └── ui/              # Activities & adapters (Chat, MainActivity, LanguageSelection)
│   │   │   └── res/                 # Layouts, drawables, and localizations (values, values-hi, values-ta, etc.)
│   │   └── test/                    # Unit and instrumentation tests
│   └── build.gradle                 # Module-level Gradle configuration
├── gradle/                          # Gradle wrapper files
├── 30_day_spoken_english_plan.html   # Interactive curriculum overview HTML
├── build.gradle                     # Project-level Gradle build configuration
├── settings.gradle                  # Gradle project settings
├── gradle.properties                # Gradle configuration properties
├── gradlew / gradlew.bat            # Gradle wrapper execution scripts
└── README.md                        # Project documentation (this file)
```

---

## 🛠️ Technology Stack

- **Platform**: Android
- **Language**: Java 17
- **UI Framework**: XML Layouts with ViewBinding & DataBinding
- **Networking**: Retrofit 2 & OkHttp 3 (ready for external API connections)
- **Database**: SQLite (via `SQLiteOpenHelper`)
- **Speech Engines**: Android Native `SpeechRecognizer` and `TextToSpeech`
- **Minimum SDK Support**: API Level 24 (Android 7.0)
- **Target SDK Support**: API Level 34 (Android 14.0)

---

## 🚀 Getting Started

### Prerequisites
- [Android Studio](https://developer.android.com/studio) (Jellyfish or newer recommended)
- Android SDK 34 installed
- Git installed on your computer

### Installation
1. **Clone the Repository**:
   ```bash
   git clone https://github.com/YOUR_USERNAME/kafi-spoken-english.git
   cd kafi-spoken-english
   ```
2. **Open in Android Studio**:
   - Launch Android Studio.
   - Select **File > Open** or choose **Open an existing project**.
   - Navigate to the cloned folder and select it.
   - Wait for Gradle to finish sync and download dependencies.

3. **Run the App**:
   - Connect an Android device (with USB debugging enabled) or start an Emulator.
   - Click the green **Run** button in the toolbar.

---

## 🔑 Configuration: Adding Gemini API Key
To enable the open-ended AI conversation assistant using Google Gemini:
1. Obtain an API Key from the Google AI Studio.
2. In the codebase, configure the Retrofit client in `GeminiHelper.java` to make HTTP calls using your API key.
3. Keep your API key secure. Never commit it to public version control (Github).

---

## 📄 License
This project is licensed under the MIT License - see the LICENSE file for details.
