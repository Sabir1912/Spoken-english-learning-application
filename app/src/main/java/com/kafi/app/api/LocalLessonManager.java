package com.kafi.app.api;

import com.kafi.app.model.LessonStep;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LocalLessonManager {
    private final Map<String, List<LessonStep>> lessons = new HashMap<>();

    private static final String[] titles = {
        "Day 01: English Alphabet & Vowels",
        "Day 02: Basic Greetings & Farewells",
        "Day 03: Introducing Yourself",
        "Day 04: Phonics — Consonant Sounds",
        "Day 05: Numbers, Days & Months",
        "Day 06: Weekend Review + Speaking Practice",
        "Day 07: Colors, Shapes & Basic Adjectives",
        "Day 08: Family & Relationships",
        "Day 09: Body Parts & Health",
        "Day 10: Food, Drinks & Ordering",
        "Day 11: Telling the Time",
        "Day 12: Directions & Places",
        "Day 13: Weekend: Vocabulary Consolidation",
        "Day 14: Clothes, Shopping & Money",
        "Day 15: Action Verbs & Present Tense",
        "Day 16: Questions — Who, What, Where, When, Why",
        "Day 17: Past Tense — Talking About Yesterday",
        "Day 18: Telephone Conversations",
        "Day 19: Expressing Likes, Dislikes & Opinions",
        "Day 20: Weekend: Conversation Marathon",
        "Day 21: Future Tense — Plans & Predictions",
        "Day 22: At the Office / Workplace",
        "Day 23: Travel & Transport",
        "Day 24: Describing People & Emotions",
        "Day 25: Polite Requests & Apologies",
        "Day 26: Medical & Emergency English",
        "Day 27: Weekend: Fluency Push",
        "Day 28: Storytelling — Talking About Events",
        "Day 29: Job Interviews & Formal English",
        "Day 30: 🎓 Graduation Day — Full Review & Test"
    };

    public LocalLessonManager(String nativeLang) {
        initLessons(nativeLang);
    }

    private void initLessons(String lang) {
        // We have 30 days of lessons. We'll populate each day with 8 steps to make it extremely detailed.
        for (int i = 0; i < titles.length; i++) {
            lessons.put(titles[i], generateDaySteps(i + 1, lang));
        }
    }

    private List<LessonStep> generateDaySteps(int dayNum, String lang) {
        List<LessonStep> steps = new ArrayList<>();
        
        // Define day content structures dynamically
        String title = "";
        String explanation = "";
        String vocab = "";
        String vocabPractice = "";
        String grammarRule = "";
        String sentencePractice = "";
        String dialoguePrompt = "";
        String quizQuestion = "";
        String quizAnswer = "";
        String homework = "";

        // Translation elements
        String explanationNat = "";
        String vocabNat = "";
        String vocabPracticeNat = "";
        String grammarRuleNat = "";
        String sentencePracticeNat = "";
        String dialoguePromptNat = "";
        String quizQuestionNat = "";
        String homeworkNat = "";

        switch (dayNum) {
            case 1:
                title = "English Alphabet & Vowels";
                explanation = "Welcome to Day 1! Today we learn about the 26 English letters and the 5 vowels: A, E, I, O, and U. Focus on the shape of your mouth when pronouncing vowels.";
                vocab = "Key Vowel Words: Apple, Elephant, Ice-cream, Orange, Umbrella.";
                vocabPractice = "Please repeat the vowels: A, E, I, O, U.";
                grammarRule = "Grammar Rule: Vowels have short and long sounds. E.g., 'Apple' (short A) vs 'Ape' (long A). Use 'an' before vowel sounds.";
                sentencePractice = "Let's speak this sentence: 'An apple is on the table.'";
                dialoguePrompt = "Tutor: What is your favorite vowel? Repeat after me: 'My favorite vowel is A.'";
                quizQuestion = "How do you translate: 'यह एक सेब है' (Hindi) / 'இது ஒரு ஆப்பிள்' (Tamil) / 'ఇది ఒక ఆపిల్' (Telugu) / 'ഇതൊരു ആപ്പിൾ ആണ്' (Malayalam)?";
                quizAnswer = "This is an apple";
                homework = "Write the English alphabet 3 times. Practice saying A-E-I-O-U aloud while recording yourself.";
                
                if ("ta".equals(lang)) {
                    explanationNat = "ஆங்கில எழுத்துக்கள் மற்றும் உயிர் எழுத்துக்கள் பற்றி இன்று விரிவாகக் கற்போம். A, E, I, O, U ஆகியவை உயிர் எழுத்துக்கள்.";
                    vocabNat = "உயிர் எழுத்து வார்த்தைகள்: Apple (ஆப்பிள்), Elephant (யானை), Ice-cream (ஐஸ்கிரீம்), Orange (ஆரஞ்சு), Umbrella (குடை).";
                    vocabPracticeNat = "தயவுசெய்து உயிர் எழுத்துக்களை சொல்லுங்கள்: A, E, I, O, U.";
                    grammarRuleNat = "இலக்கணம்: உயிர் எழுத்து ஒலிகளுக்கு முன் 'an' பயன்படுத்த வேண்டும். உதா: An apple.";
                    sentencePracticeNat = "'An apple is on the table' (ஆப்பிள் மேசை மீது உள்ளது) என்று சொல்லுங்கள்.";
                    dialoguePromptNat = "எனக்கு பின்னால் சொல்லுங்கள்: 'My favorite vowel is A.'";
                    quizQuestionNat = "மொழிபெயர்க்கவும்: 'இது ஒரு ஆப்பிள்'.";
                    homeworkNat = "வீட்டுப்பாடம்: எழுத்துக்களை 3 முறை எழுதுங்கள், ஒலிகளை ரெக்கார்ட் செய்து பயிற்சி செய்யுங்கள்.";
                } else if ("te".equals(lang)) {
                    explanationNat = "ఈరోజు మనం ఆంగ్ల వర్ణమాల మరియు అచ్చులు (Vowels) గురించి నేర్చుకుందాం. A, E, I, O, U లు అచ్చులు.";
                    vocabNat = "అచ్చు పదాలు: Apple (ఆపిల్), Elephant (ఏనుగు), Ice-cream (ఐస్ క్రీమ్), Orange (నారింజ), Umbrella (గొడుగు).";
                    vocabPracticeNat = "దయచేసి అచ్చులను పలకండి: A, E, I, O, U.";
                    grammarRuleNat = "వ్యాకరణం: అచ్చు శబ్దాల ముందు 'an' వాడాలి. ఉదాహరణకు: An apple.";
                    sentencePracticeNat = "'An apple is on the table' (ఆపిల్ టేబుల్ పై ఉంది) అని చెప్పండి.";
                    dialoguePromptNat = "నా వెనుక చెప్పండి: 'My favorite vowel is A.'";
                    quizQuestionNat = "అనువదించండి: 'ఇది ఒక ఆపిల్'.";
                    homeworkNat = "హోంవర్క్: వర్ణమాలను 3 సార్లు వ్రాయండి, మీ వాయిస్ రికార్డ్ చేసుకోండి.";
                } else if ("ml".equals(lang)) {
                    explanationNat = "ഇന്ന് നമ്മൾ ഇംഗ്ലീഷ് അക്ഷരമാലയും സ്വരാക്ഷരങ്ങളും (Vowels) പഠിക്കാൻ പോകുന്നു. A, E, I, O, U എന്നിവയാണ് സ്വരാക്ഷരങ്ങൾ.";
                    vocabNat = "സ്വരാക്ഷര പദങ്ങൾ: Apple (ആപ്പിൾ), Elephant (ആന), Ice-cream (ഐസ്ക്രീം), Orange (ഓറഞ്ച്), Umbrella (കുട).";
                    vocabPracticeNat = "ദയവായി സ്വരാക്ഷരങ്ങൾ പറയുക: A, E, I, O, U.";
                    grammarRuleNat = "വ്യാകരണം: സ്വരാക്ഷര ശബ്ദങ്ങൾക്ക് മുമ്പ് 'an' ഉപയോഗിക്കുക. ഉദാഹരണത്തിന്: An apple.";
                    sentencePracticeNat = "'An apple is on the table' (ആപ്പിൾ മേശപ്പുറത്തുണ്ട്) എന്ന് പറയുക.";
                    dialoguePromptNat = "എന്റെ കൂടെ പറയുക: 'My favorite vowel is A.'";
                    quizQuestionNat = "വിവർത്തനം ചെയ്യുക: 'ഇതൊരു ആപ്പിൾ ആണ്'.";
                    homeworkNat = "ഹോംവർക്ക്: അക്ഷരങ്ങൾ 3 തവണ എഴുതുക, ഉച്ചാരണം റെക്കോർഡ് ചെയ്യുക.";
                } else { // hi / default
                    explanationNat = "आज हम अंग्रेजी वर्णमाला और स्वरों (Vowels) के बारे में सीखेंगे। A, E, I, O, U स्वर हैं।";
                    vocabNat = "स्वर शब्द: Apple (सेब), Elephant (हाथी), Ice-cream (आइसक्रीम), Orange (संतरा), Umbrella (छाता)।";
                    vocabPracticeNat = "कृपया स्वर दोहराएं: A, E, I, O, U.";
                    grammarRuleNat = "व्याकरण: स्वर ध्वनियों से पहले 'an' का प्रयोग करें। जैसे: An apple.";
                    sentencePracticeNat = "कहे: 'An apple is on the table' (मेज पर एक सेब है)।";
                    dialoguePromptNat = "मेरे बाद दोहराएं: 'My favorite vowel is A.'";
                    quizQuestionNat = "अनुवाद करें: 'यह एक सेब है'।";
                    homeworkNat = "होमवर्क: वर्णमाला को 3 बार लिखें और स्वरों का अभ्यास रिकॉर्ड करें।";
                }
                break;

            case 2:
                title = "Basic Greetings & Farewells";
                explanation = "Welcome to Day 2! Greetings show politeness. We use 'Hello' and 'Good morning' for formal settings, and 'Hi' or 'Hey' with friends.";
                vocab = "Greetings: Hello, Good morning, Thank you, You are welcome, Goodbye.";
                vocabPractice = "Let's practice saying: 'Good morning, teacher.'";
                grammarRule = "Grammar Rule: Always use 'How are you?' to show care. The standard response is 'I am fine, thank you.'";
                sentencePractice = "Speak this conversation: 'Thank you for your help.'";
                dialoguePrompt = "Tutor: Good morning! Speak: 'Good morning, Kafi!'";
                quizQuestion = "Translate: 'धन्यवाद' (Hindi) / 'நன்றி' (Tamil) / 'ధన్యవాదాలు' (Telugu) / 'നന്ദി' (Malayalam) to English.";
                quizAnswer = "Thank you";
                homework = "Use at least 5 different greetings with your family or friends today.";
                
                if ("ta".equals(lang)) {
                    explanationNat = "அடிப்படை வாழ்த்துக்கள் மற்றும் விடைபெறுதல்களை இன்று கற்போம். இது மரியாதையை வெளிப்படுத்தும் வழிகள்.";
                    vocabNat = "வாழ்த்துக்கள்: Hello, Good morning, Thank you, You are welcome, Goodbye.";
                    vocabPracticeNat = "இப்போது சொல்லுங்கள்: 'Good morning, teacher.'";
                    grammarRuleNat = "இலக்கணம்: 'How are you?' என்ற கேள்விக்கு 'I am fine, thank you' என்று பதிலளிக்க வேண்டும்.";
                    sentencePracticeNat = "'Thank you for your help' (உங்கள் உதவிக்கு நன்றி) என்று சொல்லுங்கள்.";
                    dialoguePromptNat = "நான் சொல்லும்போது சொல்லுங்கள்: 'Good morning, Kafi!'";
                    quizQuestionNat = "மொழிபெயர்க்கவும்: 'நன்றி'.";
                    homeworkNat = "வீட்டுப்பாடம்: இன்று உங்கள் நண்பர்களிடம் 5 வகையான வாழ்த்துக்களை பயன்படுத்துங்கள்.";
                } else if ("te".equals(lang)) {
                    explanationNat = "ఈరోజు మనం ప్రాథమిక గ్రీటింగ్స్ మరియు వీడ్కోలు నేర్చుకుందాం. ఇవి మన మర్యాదను సూచిస్తాయి.";
                    vocabNat = "గ్రీటింగ్స్: Hello, Good morning, Thank you, You are welcome, Goodbye.";
                    vocabPracticeNat = "ప్రాక్టీస్ చేయండి: 'Good morning, teacher.'";
                    grammarRuleNat = "వ్యాకరణం: 'How are you?' కి సమాధానంగా 'I am fine, thank you' అని చెప్పడం సబబు.";
                    sentencePracticeNat = "'Thank you for your help' (మీ సహాయానికి ధన్యవాదాలు) అని చెప్పండి.";
                    dialoguePromptNat = "నాతో చెప్పండి: 'Good morning, Kafi!'";
                    quizQuestionNat = "అనువదించండి: 'ధన్యవాదాలు'.";
                    homeworkNat = "హోంవర్ക്: ఈరోజు మీ స్నేహితులతో కనీసం 5 సార్లు గ్రీటింగ్స్ మాట్లాడండి.";
                } else if ("ml".equals(lang)) {
                    explanationNat = "ദൈനംദിന ആശംസകളും വിടപറച്ചിലുകളും പഠിക്കാം. മറ്റുള്ളവരോട് മര്യാദയായി സംസാരിക്കാൻ ഇത് സഹായിക്കും.";
                    vocabNat = "ആശംസകൾ: Hello, Good morning, Thank you, You are welcome, Goodbye.";
                    vocabPracticeNat = "പറഞ്ഞു ശീലിക്കുക: 'Good morning, teacher.'";
                    grammarRuleNat = "വ്യാകരണം: 'How are you?' എന്ന് ചോദിച്ചാൽ 'I am fine, thank you' എന്ന് മറുപടി പറയുക.";
                    sentencePracticeNat = "'Thank you for your help' (നിങ്ങളുടെ സഹായത്തിന് നന്ദി) എന്ന് പറയുക.";
                    dialoguePromptNat = "എന്റെ കൂടെ പറയുക: 'Good morning, Kafi!'";
                    quizQuestionNat = "വിവർത്തനം ചെയ്യുക: 'നന്ദി'.";
                    homeworkNat = "ഹോംവർക്ക്: ഇന്ന് നിങ്ങളുടെ സുഹൃത്തുക്കളോട് 5 ആശംസകൾ പറഞ്ഞു പരിശീലിക്കുക.";
                } else {
                    explanationNat = "आज हम बुनियादी अभिवादन (Greetings) सीखेंगे। बातचीत शुरू करने के लिए यह बहुत महत्वपूर्ण है।";
                    vocabNat = "अभिवादन शब्द: Hello, Good morning, Thank you, You are welcome, Goodbye.";
                    vocabPracticeNat = "दोहराएं: 'Good morning, teacher.'";
                    grammarRuleNat = "व्याकरण: 'How are you?' का उत्तर देने के लिए 'I am fine, thank you' का प्रयोग करें।";
                    sentencePracticeNat = "कहे: 'Thank you for your help' (मदद के लिए धन्यवाद)।";
                    dialoguePromptNat = "जवाब दें: 'Good morning, Kafi!'";
                    quizQuestionNat = "अनुवाद करें: 'धन्यवाद'।";
                    homeworkNat = "होमवर्क: आज कम से कम 5 लोगों का अंग्रेजी में अभिवादन करें।";
                }
                break;

            case 3:
                title = "Introducing Yourself";
                explanation = "Today we learn how to introduce ourselves. State your name, where you are from, and your profession. This is key for interviews.";
                vocab = "Key Terms: Name, Live, From, Work, Student, Engineer.";
                vocabPractice = "Practice speaking: 'I am a student.'";
                grammarRule = "Grammar Rule: Use 'I am' for yourself, and 'He is' or 'She is' for others. E.g., 'I am Rajesh. She is my sister.'";
                sentencePractice = "Say this introduction: 'My name is Rahul and I live in Delhi.'";
                dialoguePrompt = "Tutor: Tell me, what is your name? Speak: 'My name is... (your name)'";
                quizQuestion = "Translate: 'मेरा नाम राहुल है' (Hindi) / 'என் பெயர் ராகுல்' (Tamil) / 'నా పేరు రాహుల్' (Telugu) / 'എന്റെ പേര് രാഹുൽ എന്നാണ്' (Malayalam).";
                quizAnswer = "My name is Rahul";
                homework = "Write a 5-sentence paragraph about yourself and read it in front of the mirror.";
                
                if ("ta".equals(lang)) {
                    explanationNat = "உங்களை அறிமுகப்படுத்துவது எப்படி என்று இன்று கற்போம். உங்கள் பெயர், ஊர் மற்றும் வேலை ஆகியவற்றை கூறலாம்.";
                    vocabNat = "முக்கிய வார்த்தைகள்: Name (பெயர்), Live (வாசிப்பது), From (இருந்து), Work (வேலை), Student (மாணவர்).";
                    vocabPracticeNat = "பயிற்சி செய்ய சொல்லுங்கள்: 'I am a student.'";
                    grammarRuleNat = "இலக்கணம்: உங்களைப் பற்றி பேச 'I am' என்றும் மற்றவரைப் பற்றி பேச 'She/He is' என்றும் பயன்படுத்தவும்.";
                    sentencePracticeNat = "'My name is Rahul and I live in Delhi' (என் பெயர் ராகுல், நான் டெல்லியில் வசிக்கிறேன்) என்று சொல்லுங்கள்.";
                    dialoguePromptNat = "உங்களது பெயரைச் சொல்லுங்கள்: 'My name is...'";
                    quizQuestionNat = "மொழிபெயர்க்கவும்: 'என் பெயர் ராகுல்'.";
                    homeworkNat = "வீட்டுப்பாடம்: உங்களைப் பற்றி 5 வாக்கியங்கள் எழுதி கண்ணாடியின் முன் பேசிப் பழகவும்.";
                } else if ("te".equals(lang)) {
                    explanationNat = "ఈరోజు మనం మనల్ని మనం ఎలా పరిచయం చేసుకోవాలో నేర్చుకుందాం. మీ పేరు, మీ ఊరు వివరాలు చెప్పడం ముఖ్యం.";
                    vocabNat = "కీలక పదాలు: Name (పేరు), Live (నివసించడం), From (నుండి), Work (పని), Student (విద్యార్థి).";
                    vocabPracticeNat = "పలకండి: 'I am a student.'";
                    grammarRuleNat = "వ్యాకరణం: మీ గురించి చెప్పేటప్పుడు 'I am' అని, ఇతరుల గురించి చెప్పేటప్పుడు 'He/She is' అని వాడాలి.";
                    sentencePracticeNat = "'My name is Rahul and I live in Delhi' (నా పేరు రాహుల్ మరియు నేను ఢిల్లీలో నివసిస్తున్నాను) అని చెప్పండి.";
                    dialoguePromptNat = "మీ పేరు చెప్పండి: 'My name is...'";
                    quizQuestionNat = "అనువదించండి: 'నా పేరు రాహుల్'.";
                    homeworkNat = "హోంవర్క్: మీ గురించి 5 వాக்கியాలు వ్రాసి అద్దం ముందు నిలబడి మాట్లాడండి.";
                } else if ("ml".equals(lang)) {
                    explanationNat = "ഇന്ന് നമ്മൾ സ്വയം പരിചയപ്പെടുത്താൻ പഠിക്കുന്നു. പേര്, നാട്, തൊഴിൽ എന്നിവ എങ്ങനെ ഇംഗ്ലീഷിൽ പറയാമെന്ന് മനസ്സിലാക്കാം.";
                    vocabNat = "പ്രധാന പദങ്ങൾ: Name (പേര്), Live (താമസിക്കുന്നു), From (നിന്ന്), Work (ജോലി), Student (വിദ്യാർത്ഥി).";
                    vocabPracticeNat = "പറഞ്ഞു ശീലിക്കുക: 'I am a student.'";
                    grammarRuleNat = "വ്യാകരണം: സ്വന്തം പേരിനൊപ്പം 'I am' എന്നും മറ്റൊരാളെപ്പറ്റി പറയുമ്പോൾ 'He/She is' എന്നും ഉപയോഗിക്കുക.";
                    sentencePracticeNat = "'My name is Rahul and I live in Delhi' (എന്റെ പേര് രാഹുൽ എന്നാണ്, ഞാൻ ഡൽഹിയിൽ താമസിക്കുന്നു) എന്ന് പറയുക.";
                    dialoguePromptNat = "നിങ്ങളുടെ പേര് പറയുക: 'My name is...'";
                    quizQuestionNat = "വിവർത്തനം ചെയ്യുക: 'എന്റെ പേര് രാഹുൽ എന്നാണ്'.";
                    homeworkNat = "ഹോംവർക്ക്: നിങ്ങളെക്കുറിച്ച് 5 വരികൾ എഴുതി കണ്ണാടിയുടെ മുൻപിൽ നിന്ന് പറയുക.";
                } else {
                    explanationNat = "आज हम सीखेंगे कि अपना परिचय (Self-Introduction) कैसे दें। नाम, काम और शहर बताना सीखें।";
                    vocabNat = "महत्वपूर्ण शब्द: Name (नाम), Live (रहना), From (से), Work (काम), Student (छात्र)।";
                    vocabPracticeNat = "अभ्यास करें: 'I am a student.'";
                    grammarRuleNat = "व्याकरण: अपने लिए 'I am' का प्रयोग करें, दूसरों के लिए 'He is' या 'She is'।";
                    sentencePracticeNat = "कहे: 'My name is Rahul and I live in Delhi' (मेरा नाम राहुल है और मैं दिल्ली में रहता हूँ)।";
                    dialoguePromptNat = "अपना नाम बताएं: 'My name is...'";
                    quizQuestionNat = "अनुवाद करें: 'मेरा नाम राहुल है'।";
                    homeworkNat = "होमवर्क: अपने बारे में 5 वाक्य लिखें और आईने के सामने खड़े होकर बोलें।";
                }
                break;

            default:
                // Dynamic generator for Days 4 to 30 based on the titles
                title = titles[dayNum - 1];
                explanation = "Welcome to " + title + ". Today we will expand your English vocabulary and conversational fluency on this topic. Let's practice speaking.";
                vocab = "Vocabulary words related to: " + title + ". Let's practice these words in full sentences.";
                vocabPractice = "Please say: 'I want to practice " + title + " today.'";
                grammarRule = "Grammar Rule: Practice proper subject-verb agreement and pronunciation markers for this unit.";
                sentencePractice = "Speak this topic sentence: 'Learning English requires patience and continuous effort.'";
                dialoguePrompt = "Tutor: Do you agree that this lesson is useful? Say: 'Yes, this lesson is helpful.'";
                quizQuestion = "Repeat clearly: 'I am building my confidence day by day.'";
                quizAnswer = "I am building my confidence day by day";
                homework = "Write down 5 sentences about today's topic and read them out loud 3 times.";

                if ("ta".equals(lang)) {
                    explanationNat = "இந்த பாடத்திற்கு உங்களை வரவேற்கிறோம்: " + title + ". இன்று நாம் இந்த தலைப்பில் புதிய வார்த்தைகளை கற்றுக்கொள்ளப் போகிறோம்.";
                    vocabNat = "தலைப்பு சார்ந்த வார்த்தைகள். வாக்கியங்களில் அமைத்துப் பேசுவோம்.";
                    vocabPracticeNat = "தயவுசெய்து சொல்லுங்கள்: 'I want to practice today.'";
                    grammarRuleNat = "இலக்கணம்: சரியான இலக்கண விதிகளுடன் சொற்களை இணைத்துப் பேசுங்கள்.";
                    sentencePracticeNat = "'Learning English requires patience' (ஆங்கிலம் கற்க பொறுமை தேவை) என்று சொல்லுங்கள்.";
                    dialoguePromptNat = "எனக்கு பின்னால் சொல்லுங்கள்: 'Yes, this lesson is helpful.'";
                    quizQuestionNat = "தெளிவாக சொல்லுங்கள்: 'I am building my confidence day by day.'";
                    homeworkNat = "வீட்டுப்பாடம்: இன்று கற்ற தலைப்பில் 5 வாக்கியங்கள் எழுதி 3 முறை சத்தமாக வாசிக்கவும்.";
                } else if ("te".equals(lang)) {
                    explanationNat = "ఈ పాఠానికి మీకు స్వాగతం: " + title + ". ఈరోజు మనం ఈ అంశానికి సంబంధించిన నూతన పదజాలం మరియు సంభాషణలు నేర్చుకుందాం.";
                    vocabNat = "ఈ అంశానికి సంబంధించిన పదాలు. వాక్యాలలో ఉపయోగించండి.";
                    vocabPracticeNat = "దయచేసి చెప్పండి: 'I want to practice today.'";
                    grammarRuleNat = "వ్యాకరణం: వాక్య నిర్మాణం మరియు ఉచ్చారణను సరిగ్గా గమనించండి.";
                    sentencePracticeNat = "'Learning English requires patience' (ఇంగ్లీష్ నేర్చుకోవడానికి సహనం అవసరం) అని చెప్పండి.";
                    dialoguePromptNat = "నా వెనుక చెప్పండి: 'Yes, this lesson is helpful.'";
                    quizQuestionNat = "స్పష్టంగా పలకండి: 'I am building my confidence day by day.'";
                    homeworkNat = "హోంవర్క్: ఈ రోజు నేర్చుకున్న అంశంపై 5 వాక్యాలు వ్రాసి 3 సార్లు గట్టిగా చదవండి.";
                } else if ("ml".equals(lang)) {
                    explanationNat = "ഈ പാഠത്തിലേക്ക് സ്വാഗതം: " + title + ". ഇന്ന് നമ്മൾ ഈ വിഷയവുമായി ബന്ധപ്പെട്ട കൂടുതൽ വാക്കുകളും ആശയവിനിമയ രീതികളും പഠിക്കും.";
                    vocabNat = "വിഷയവുമായി ബന്ധപ്പെട്ട പദാവലി. പൂർണ്ണ വാക്യങ്ങളിൽ പറഞ്ഞു പരിശീലിക്കാം.";
                    vocabPracticeNat = "ദയവായി പറയുക: 'I want to practice today.'";
                    grammarRuleNat = "വ്യാകരണം: വാക്യഘടനയും ശരിയായ ഉച്ചാരണവും ശ്രദ്ധിക്കുക.";
                    sentencePracticeNat = "'Learning English requires patience' (ഇംഗ്ലീഷ് പഠിക്കാൻ ക്ഷമ ആവശ്യമാണ്) എന്ന് പറയുക.";
                    dialoguePromptNat = "എന്റെ കൂടെ പറയുക: 'Yes, this lesson is helpful.'";
                    quizQuestionNat = "വ്യക്തമായി പറയുക: 'I am building my confidence day by day.'";
                    homeworkNat = "ഹോംവർക്ക്: ഈ വിഷയത്തിൽ 5 വാക്യങ്ങൾ എഴുതി 3 തവണ ഉറക്കെ വായിക്കുക.";
                } else {
                    explanationNat = "इस पाठ में आपका स्वागत है: " + title + "। आज हम इस विषय से जुड़े शब्द और बातचीत का अभ्यास करेंगे।";
                    vocabNat = "विषय से संबंधित शब्दावली। वाक्यों में अभ्यास करें।";
                    vocabPracticeNat = "कृपया कहें: 'I want to practice today.'";
                    grammarRuleNat = "व्याकरण: उचित वाक्य संरचना और उच्चारण पर ध्यान दें।";
                    sentencePracticeNat = "कहे: 'Learning English requires patience' (अंग्रेजी सीखने के लिए धैर्य की आवश्यकता होती है)।";
                    dialoguePromptNat = "मेरे बाद दोहराएं: 'Yes, this lesson is helpful.'";
                    quizQuestionNat = "स्पष्ट रूप से कहें: 'I am building my confidence day by day.'";
                    homeworkNat = "होमवर्क: आज के विषय पर 5 वाक्य लिखें और उन्हें 3 बार जोर से पढ़ें।";
                }
                break;
        }

        // Build the 8 interactive steps
        steps.add(new LessonStep("Concept Introduction: " + explanation, getNativePrefix(lang, "concept") + explanationNat, false));
        steps.add(new LessonStep("Vocabulary Builder: " + vocab, getNativePrefix(lang, "vocab") + vocabNat, false));
        steps.add(new LessonStep("Vocabulary Practice (Repeat after me): " + vocabPractice, getNativePrefix(lang, "practice") + vocabPracticeNat, true));
        steps.add(new LessonStep("Grammar Corner: " + grammarRule, getNativePrefix(lang, "grammar") + grammarRuleNat, false));
        steps.add(new LessonStep("Sentence Practice (Speak this): " + sentencePractice, getNativePrefix(lang, "sentence") + sentencePracticeNat, true));
        steps.add(new LessonStep("Dialogue Simulation: " + dialoguePrompt, getNativePrefix(lang, "dialogue") + dialoguePromptNat, true));
        steps.add(new LessonStep("Daily Quiz Challenge: " + quizQuestion, getNativePrefix(lang, "quiz") + quizQuestionNat, true));
        steps.add(new LessonStep("Wrap-up & Homework: " + homework, getNativePrefix(lang, "homework") + homeworkNat, false, 
            getVideoTitleForDay(dayNum), getVideoUrlForDay(dayNum)));

        return steps;
    }

    private String getNativePrefix(String lang, String stepType) {
        if ("ta".equals(lang)) {
            switch (stepType) {
                case "concept": return "விளக்கம்: ";
                case "vocab": return "சொற்களஞ்சியம்: ";
                case "practice": return "பயிற்சி: ";
                case "grammar": return "இலக்கணம்: ";
                case "sentence": return "வாக்கியப் பயிற்சி: ";
                case "dialogue": return "உரையாடல்: ";
                case "quiz": return "வினாடி வினா: ";
                case "homework": return "வீட்டுப்பாடம்: ";
            }
        } else if ("te".equals(lang)) {
            switch (stepType) {
                case "concept": return "వివరణ: ";
                case "vocab": return "పదజాలం: ";
                case "practice": return "అభ్యాసం: ";
                case "grammar": return "వ్యాకరణం: ";
                case "sentence": return "వాక్య అభ్యాసం: ";
                case "dialogue": return "సంభాషణ: ";
                case "quiz": return "క్విజ్: ";
                case "homework": return "హోంవర్క్: ";
            }
        } else if ("ml".equals(lang)) {
            switch (stepType) {
                case "concept": return "വിശദീകരണം: ";
                case "vocab": return "പദാവലി: ";
                case "practice": return "പരിശീലനം: ";
                case "grammar": return "വ്യാകരണം: ";
                case "sentence": return "വാക്യ പരിശീലനം: ";
                case "dialogue": return "സംഭാഷണം: ";
                case "quiz": return "ക്വിസ്: ";
                case "homework": return "ഹോംവർക്ക്: ";
            }
        } else if ("en".equals(lang)) {
            switch (stepType) {
                case "concept": return "Explanation: ";
                case "vocab": return "Vocabulary: ";
                case "practice": return "Practice: ";
                case "grammar": return "Grammar: ";
                case "sentence": return "Sentence Practice: ";
                case "dialogue": return "Dialogue: ";
                case "quiz": return "Quiz: ";
                case "homework": return "Homework: ";
            }
        } else { // hi or default
            switch (stepType) {
                case "concept": return "स्पष्टीकरण: ";
                case "vocab": return "शब्दावली: ";
                case "practice": return "अभ्यास: ";
                case "grammar": return "व्याकरण: ";
                case "sentence": return "वाक्य अभ्यास: ";
                case "dialogue": return "वार्तालाप: ";
                case "quiz": return "प्रश्नोत्तरी: ";
                case "homework": return "गृहकार्य: ";
            }
        }
        return "";
    }

    private String getVideoTitleForDay(int day) {
        switch (day) {
            case 1: return "Rachel's English: English Alphabet Pronunciation";
            case 2: return "English Greetings for Beginners";
            case 3: return "How to Introduce Yourself in English";
            case 4: return "Indian English Pronunciation Mistakes";
            case 5: return "Numbers Days Months in English";
            case 6: return "📺 SERIES: Speak English with Misterduncan (YouTube) — Episodes 1 & 2";
            case 7: return "English Adjectives for Beginners";
            case 8: return "Family Members in English";
            case 9: return "Body Parts English Vocabulary";
            case 10: return "English at a Restaurant — Ordering Food";
            case 11: return "Telling Time in English";
            case 12: return "Giving Directions in English";
            case 13: return "📺 SERIES: BBC Learning English — The Flatmates (Episodes 1–4, YouTube)";
            case 14: return "English for Shopping — Dialogues";
            case 15: return "English Present Tense for Beginners";
            case 16: return "Question Words in English — Who What Where";
            case 17: return "Past Tense English — Regular and Irregular Verbs";
            case 18: return "Phone Conversation in English";
            case 19: return "Expressing Opinions in English";
            case 20: return "📺 SERIES: Speak English with Misterduncan Episodes 3 & 4 + Mind Your Language S1E1 (YouTube)";
            case 21: return "Future Tense Will and Going To";
            case 22: return "English for the Workplace — Office Conversations";
            case 23: return "English for Travel and Transport";
            case 24: return "Describing People in English";
            case 25: return "Polite English — Requests and Apologies";
            case 26: return "English at the Doctor — Medical Conversations";
            case 27: return "📺 SERIES: English Adda by LearnEx — Episodes 1–5 (YouTube)";
            case 28: return "Storytelling in English — Connectors";
            case 29: return "Job Interview in English — Tips for Indian Beginners";
            case 30: return "📺 Celebrate: Watch 1 full episode of any English talk show / TED-Ed";
            default: return null;
        }
    }

    private String getVideoUrlForDay(int day) {
        switch (day) {
            case 1: return "https://www.youtube.com/results?search_query=english+alphabet+pronunciation+for+beginners+India";
            case 2: return "https://www.youtube.com/results?search_query=english+greetings+for+beginners+Tamil+Hindi";
            case 3: return "https://www.youtube.com/results?search_query=introduce+yourself+in+english+beginner+Indian";
            case 4: return "https://www.youtube.com/results?search_query=common+pronunciation+mistakes+Indian+English+beginners";
            case 5: return "https://www.youtube.com/results?search_query=numbers+days+months+english+for+beginners+India";
            case 6: return "https://www.youtube.com/results?search_query=Mister+Duncan+speak+english+episode+1";
            case 7: return "https://www.youtube.com/results?search_query=basic+english+adjectives+for+beginners";
            case 8: return "https://www.youtube.com/results?search_query=family+members+english+vocabulary+beginner";
            case 9: return "https://www.youtube.com/results?search_query=body+parts+english+vocabulary+beginners+India";
            case 10: return "https://www.youtube.com/results?search_query=ordering+food+english+conversation+beginner";
            case 11: return "https://www.youtube.com/results?search_query=telling+time+in+english+for+beginners";
            case 12: return "https://www.youtube.com/results?search_query=giving+directions+in+english+beginner+conversation";
            case 13: return "https://www.youtube.com/results?search_query=BBC+learning+english+flatmates+episode+1";
            case 14: return "https://www.youtube.com/results?search_query=english+shopping+conversation+dialogue+beginner";
            case 15: return "https://www.youtube.com/results?search_query=present+tense+english+grammar+beginners+India";
            case 16: return "https://www.youtube.com/results?search_query=wh+questions+english+for+beginners+Indian";
            case 17: return "https://www.youtube.com/results?search_query=past+tense+english+grammar+beginner+India";
            case 18: return "https://www.youtube.com/results?search_query=english+phone+conversation+dialogue+beginner";
            case 19: return "https://www.youtube.com/results?search_query=expressing+opinions+likes+dislikes+english+beginner";
            case 20: return "https://www.youtube.com/results?search_query=Mind+Your+Language+season+1+episode+1";
            case 21: return "https://www.youtube.com/results?search_query=will+going+to+future+tense+english+beginners";
            case 22: return "https://www.youtube.com/results?search_query=english+workplace+office+conversation+beginner+India";
            case 23: return "https://www.youtube.com/results?search_query=english+travel+transport+conversation+beginner";
            case 24: return "https://www.youtube.com/results?search_query=describing+people+feelings+english+vocabulary+beginner";
            case 25: return "https://www.youtube.com/results?search_query=polite+english+requests+apologies+beginner";
            case 26: return "https://www.youtube.com/results?search_query=english+doctor+medical+conversation+dialogue+beginner";
            case 27: return "https://www.youtube.com/results?search_query=English+Adda+LearnEx+spoken+english+India";
            case 28: return "https://www.youtube.com/results?search_query=storytelling+connectors+english+fluency+beginner";
            case 29: return "https://www.youtube.com/results?search_query=english+job+interview+tips+Indian+beginner";
            case 30: return "https://www.youtube.com/results?search_query=TED+Ed+short+talk+english+learner+friendly";
            default: return null;
        }
    }

    public String getTranslation(String lang, String key) {
        if ("ta".equals(lang)) {
            switch (key) {
                case "greeting_intro": return "வணக்கம்! நான் காபி, உங்கள் ஆங்கில ஆசிரியர். முதல் நாளுக்கு உங்களை வரவேற்கிறேன்.";
                case "greeting_concept": return "இன்று நாம் அடிப்படை வாழ்த்துக்களைக் கற்றுக்கொள்வோம். ஆங்கிலத்தில், நீங்கள் யாரையாவது சந்திக்கும்போது, 'Hello' என்று சொல்லுங்கள்.";
                case "greeting_try": return "இப்போது, அதைச் சொல்ல முயற்சி செய்யுங்கள். மைக்ரோஃபோனை அழுத்தி 'Hello Kafi' என்று சொல்லுங்கள்.";
                case "greeting_hi": return "சிறப்பு! நண்பர்களிடம் 'Hi' என்றும் சொல்லலாம். 'Hello' என்பது சற்று முறையானது.";
                case "greeting_how": return "யாராவது எப்படி இருக்கிறார்கள் என்று கேட்க, 'How are you?' என்று சொல்லுங்கள். இப்போது முயற்சி செய்யுங்கள்!";
                case "intro_start": return "வணக்கம்! இன்று நாம் நம்மை எப்படி அறிமுகப்படுத்துவது என்று கற்றுக்கொள்வோம்.";
                case "intro_concept": return "உங்கள் பெயரைச் சொல்ல, 'My name is...' அல்லது 'I am...' என்று சொல்லுங்கள். உதாரணமாக: 'My name is Kafi'.";
                case "intro_try": return "முயற்சி செய்யுங்கள்! உங்கள் பெயரைச் சொல்லுங்கள். உதாரணமாக: 'My name is Rajesh'.";
                case "generic_welcome": return "இந்த பாடத்திற்கு உங்களை வரவேற்கிறோம்";
                case "generic_practice": return "இந்தத் தலைப்பு தொடர்பான சில வாக்கியங்களைப் பயிற்சி செய்வோம். எனக்குப் பின்னால் சொல்லுங்கள்.";
                case "generic_sentence": return "நான் ஒவ்வொரு நாளும் ஆங்கிலம் கற்கிறேன்.";
                case "assistant_hello": return "வணக்கம்! நான் உங்கள் AI உதவியாளர். இன்று ஆங்கிலத்தில் உங்களுக்கு நான் எப்படி உதவ முடியும்?";
                case "assistant_grammar": return "இலக்கணம் என்பது ஆங்கிலத்திற்கான விதிகளின் தொகுப்பாகும். காலம், வினைச்சொற்கள் மற்றும் பலவற்றில் நான் உங்களுக்கு உதவ முடியும்.";
                case "assistant_fallback": return "அது ஒரு சிறந்த கேள்வி! நான் இன்னும் கற்றுக்கொண்டிருக்கிறேன், ஆனால் நீங்கள் வாழ்த்துங்கள் அல்லது அடிப்படை இலக்கணம் பற்றி கேட்டுப் பார்க்கலாம்.";
            }
        } else if ("te".equals(lang)) {
            switch (key) {
                case "greeting_intro": return "నమస్కారం! నేను కాఫీ, మీ ఇంగ్లీష్ ట్యూటర్. మొదటి రోజుకు మీకు స్వాగతం.";
                case "greeting_concept": return "ఈరోజు మనం ప్రాథమిక గ్రీటింగ్స్ నేర్చుకుందాం. ఇంగ్లీష్ లో, మీరు ఎవరినైనా కలిసినప్పుడు 'Hello' అని చెప్పండి.";
                case "greeting_try": return "ఇప్పుడు, అది చెప్పడానికి ప్రయత్నించండి. మైక్రోఫోన్ నొక్కి 'Hello Kafi' అని చెప్పండి.";
                case "greeting_hi": return "చాలా బాగుంది! స్నేహితులకు 'Hi' అని కూడా చెప్పవచ్చు. 'Hello' కొంచెం ఫార్మల్.";
                case "greeting_how": return "ఎవరైనా ఎలా ఉన్నారని అడగడానికి 'How are you?' అని చెప్పండి. ఇప్పుడు ప్రయత్নন্দి!";
                case "intro_start": return "నమస్కారం! ఈరోజు మనం మనల్ని మనం ఎలా పరిచయం చేసుకోవాలో నేర్చుకుందాం.";
                case "intro_concept": return "మీ పేరు చెప్పడానికి 'My name is...' లేదా 'I am...' అని చెప్పండి. ఉదాహరణకు: 'My name is Kafi'.";
                case "intro_try": return "ప్రయత్నించండి! మీ పేరు చెప్పండి. ఉదాహరణకు: 'My name is Rajesh'.";
                case "generic_welcome": return "ఈ పాఠానికి మీకు స్వాగతం";
                case "generic_practice": return "ఈ అంశానికి సంబంధించిన కొన్ని వాక్యాలను అభ్యాసం చేద్దాం. నా తర్వాత చెప్పండి.";
                case "generic_sentence": return "నేను ప్రతిరోజూ ఇంగ్లీష్ నేర్చుకుంటున్నాను.";
                case "assistant_hello": return "నమస్కారం! నేను మీ AI అసిస్టెంట్. ఈరోజు ఇంగ్లీష్ లో మీకు నేను ఎలా సహాయపడగలను?";
                case "assistant_grammar": return "గ్రామర్ అంటే ఇంగ్లీష్ నియమాల సముదాయం. కాలాలు, క్రియలు మరియు మరిన్నింటిలో నేను మీకు సహాయం చేయగలను.";
                case "assistant_fallback": return "అది చాలా మంచి ప్రశ్న! నేను ఇంకా నేర్చుకుంటున్నాను, కానీ మీరు గ్రీటింగ్స్ లేదా ప్రాథమిక వ్యాకరణం గురించి అడిగి చూడవచ్చు.";
            }
        } else if ("ml".equals(lang)) {
            switch (key) {
                case "greeting_intro": return "നമസ്കാരം! ഞാൻ കഫി, നിങ്ങളുടെ ഇംഗ്ലീഷ് ട്യൂട്ടറാണ്. ഒന്നാം ദിവസത്തിലേക്ക് സ്വാഗതം.";
                case "greeting_concept": return "ഇന്ന് നമ്മൾ അടിസ്ഥാന ആശംസകൾ പഠിക്കും. ഇംഗ്ലീഷിൽ ആരെങ്കിലും കാണുമ്പോൾ 'Hello' എന്ന് പറയുക.";
                case "greeting_try": return "ഇനി ഇതൊന്ന് പറഞ്ഞു നോക്കൂ. മൈക്രോഫോൺ അമർത്തി 'Hello Kafi' എന്ന് പറയുക.";
                case "greeting_hi": return "വളരെ നന്നായിരിക്കുന്നു! കൂട്ടുകാരോട് 'Hi' എന്നും പറയാം. 'Hello' കുറച്ചുകൂടി ഔപചാരികമാണ്.";
                case "greeting_how": return "സുഖമാണോ എന്ന് ചോദിക്കാൻ 'How are you?' എന്ന് പറയുക. ഇപ്പോൾ തന്നെ പരീക്ഷിച്ചു നോക്കൂ!";
                case "intro_start": return "നമസ്കാരം! ഇന്ന് നമ്മൾ സ്വയം പരിചയപ്പെടുത്താൻ പഠിക്കും.";
                case "intro_concept": return "നിങ്ങളുടെ പേര് പറയാൻ 'My name is...' അല്ലെങ്കിൽ 'I am...' എന്ന് പറയുക. ഉദാഹരണത്തിന്: 'My name is Kafi'.";
                case "intro_try": return "പരീക്ഷിച്ച് നോക്കൂ! നിങ്ങളുടെ പേര് പറയൂ. ഉദാഹരണത്തിന്: 'My name is Rajesh'.";
                case "generic_welcome": return "ഈ പാഠത്തിലേക്ക് സ്വാഗതം";
                case "generic_practice": return "ഈ വിഷയവുമായി ബന്ധപ്പെട്ട ചില വാക്യങ്ങൾ നമുക്ക് പരിശീലിക്കാം. എന്റെ പുറകെ പറയുക.";
                case "generic_sentence": return "ഞാൻ എല്ലാ ദിവസവും ഇംഗ്ലീഷ് പഠിക്കുന്നു.";
                case "assistant_hello": return "നമസ്കാരം! ഞാൻ നിങ്ങളുടെ AI അസിസ്റ്റന്റാണ്. ഇന്ന് ഇംഗ്ലീഷ് പഠിക്കാൻ നിങ്ങളെ ഞാൻ എങ്ങനെ സഹായിക്കണം?";
                case "assistant_grammar": return "വ്യാകരണം എന്നാൽ ഇംഗ്ലീഷ് ഭാഷയിലെ നിയമങ്ങളാണ്. ക്രിയകൾ, കാലങ്ങൾ എന്നിവ മനസ്സിലാക്കാൻ ഞാൻ സഹായിക്കാം.";
                case "assistant_fallback": return "അതൊരു നല്ല ചോദ്യമാണ്! ഞാൻ പഠിച്ചു വരുന്നതേയുള്ളൂ, എങ്കിലും ആശംസകളെക്കുറിച്ചോ വ്യാകരണത്തെക്കുറിച്ചോ നിങ്ങൾക്ക് ചോദിക്കാം.";
            }
        }
        // Hindi fallback
        switch (key) {
            case "greeting_intro": return "नमस्ते! मैं काफी हूँ, आपकी अंग्रेजी ट्यूटर। डे 1 में आपका स्वागत है।";
            case "greeting_concept": return "आज हम बुनियादी अभिवादन सीखेंगे। अंग्रेजी में, जब आप किसी से मिलते हैं, तो आप 'Hello' कहते हैं।";
            case "greeting_try": return "अब, इसे बोलने का प्रयास करें। माइक्रोफ़ोन दबाएं और 'Hello Kafi' कहें।";
            case "greeting_hi": return "बहुत बढ़िया! आप दोस्तों से 'Hi' भी कह सकते हैं। 'Hello' अधिक औपचारिक है।";
            case "greeting_how": return "यह पूछने के लिए कि कोई कैसा है, कहें: 'How are you?'. अब कोशिश करें!";
            case "intro_start": return "नमस्ते! आज हम सीखेंगे कि अपना परिचय कैसे दें।";
            case "intro_concept": return "अपना नाम बताने के लिए कहें: 'My name is...' या 'I am...'। उदाहरण के लिए: 'मेरा नाम काफी है'।";
            case "intro_try": return "कोशिश करें! अपना नाम बोलें। जैसे: 'My name is Rajesh'।";
            case "generic_welcome": return "इस पाठ में आपका स्वागत है";
            case "generic_practice": return "आइए इस विषय से संबंधित कुछ वाक्यों का अभ्यास करें। मेरे बाद दोहराएं।";
            case "generic_sentence": return "मैं हर दिन अंग्रेजी सीख रहा हूँ।";
            case "assistant_hello": return "नमस्ते! मैं आपका एआई सहायक हूँ। आज मैं अंग्रेजी में आपकी कैसे मदद कर सकता हूँ?";
            case "assistant_grammar": return "व्याकरण अंग्रेजी के नियमों का समूह है। मैं काल, क्रिया और बहुत कुछ में आपकी मदद कर सकता हूँ।";
            case "assistant_fallback": return "यह एक बहुत अच्छा सवाल है! मैं अभी भी सीख रहा हूँ, लेकिन आप अभिवादन या बुनियादी व्याकरण के बारे में पूछने का प्रयास कर सकते हैं।";
        }
        return "Explanation in your native language";
    }

    public List<LessonStep> getLessonSteps(String title, String lang) {
        if (lessons.containsKey(title)) {
            return lessons.get(title);
        }
        // Generic fallback for other days
        List<LessonStep> generic = new ArrayList<>();
        generic.add(new LessonStep("Welcome to this lesson on: " + title, 
            getTranslation(lang, "generic_welcome") + ": " + title, false));
        generic.add(new LessonStep("Let's practice some sentences related to this topic. Repeat after me.", 
            getTranslation(lang, "generic_practice"), false));
        generic.add(new LessonStep("I am learning English every day.", 
            getTranslation(lang, "generic_sentence"), true));
        return generic;
    }
}
