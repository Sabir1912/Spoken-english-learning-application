package com.kafi.app;

import org.junit.Test;
import static org.junit.Assert.*;
import com.kafi.app.api.LocalLessonManager;
import com.kafi.app.model.LessonStep;
import java.util.List;

public class LessonManagerTest {

    @Test
    public void testLessonRetrieval() {
        // Test Tamil
        LocalLessonManager managerTa = new LocalLessonManager("ta");
        List<LessonStep> stepsTa = managerTa.getLessonSteps("Day 01: English Alphabet & Vowels", "ta");
        
        assertNotNull(stepsTa);
        assertEquals(8, stepsTa.size());
        
        // Check first step
        LessonStep first = stepsTa.get(0);
        assertTrue(first.getEnglishText().contains("letters"));
        assertTrue(first.getNativeExplanation().contains("உயிர் எழுத்துக்கள்"));
        assertFalse(first.isRequiresResponse());
        
        // Check final step with video
        LessonStep last = stepsTa.get(7);
        assertEquals("Rachel's English: English Alphabet Pronunciation", last.getVideoTitle());
        assertEquals("https://www.youtube.com/results?search_query=english+alphabet+pronunciation+for+beginners+India", last.getVideoUrl());
    }

    @Test
    public void testMalayalamSupport() {
        // Test Malayalam
        LocalLessonManager managerMl = new LocalLessonManager("ml");
        List<LessonStep> stepsMl = managerMl.getLessonSteps("Day 02: Basic Greetings & Farewells", "ml");
        
        assertNotNull(stepsMl);
        assertEquals(8, stepsMl.size());
        
        // Check greeting translation
        String helloText = managerMl.getTranslation("ml", "greeting_intro");
        assertTrue(helloText.contains("കഫി"));
        
        // Check video suggestion on last step
        LessonStep last = stepsMl.get(7);
        assertEquals("English Greetings for Beginners", last.getVideoTitle());
    }

    @Test
    public void testLanguageFallbacks() {
        LocalLessonManager manager = new LocalLessonManager("en");
        String helloHindi = manager.getTranslation("hi", "greeting_intro");
        assertTrue(helloHindi.contains("नमस्ते"));
    }

    @Test
    public void testAllThirtyDaysMapped() {
        LocalLessonManager manager = new LocalLessonManager("hi");
        String[] titles = {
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

        for (int i = 0; i < titles.length; i++) {
            List<LessonStep> steps = manager.getLessonSteps(titles[i], "hi");
            assertNotNull("Steps should not be null for day " + (i + 1), steps);
            assertEquals("Day " + (i + 1) + " should have exactly 8 steps", 8, steps.size());
            
            // Check final step
            LessonStep last = steps.get(7);
            assertNotNull("Video title should not be null for day " + (i + 1), last.getVideoTitle());
            assertNotNull("Video URL should not be null for day " + (i + 1), last.getVideoUrl());
            assertTrue("Video URL should start with http for day " + (i + 1), last.getVideoUrl().startsWith("http"));
        }
    }
}
