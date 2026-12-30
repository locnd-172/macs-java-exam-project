package com.alongtheway.fixture;

import com.alongtheway.domain.narrative.NarrativeContent;

import java.util.Map;

/**
 * Made-up narration used by the unit tests.
 */
public final class TestNarration {

    private TestNarration() {
    }

    private static Map<String, String> characterTexts(String name) {
        return Map.of(
            "encounter", name + " - encounter.",
            "journal", name + " - journal.",
            "default", name + " - default."
        );
    }

    public static NarrativeContent content() {
        return new NarrativeContent(
            "intro",
            "ending",

            // locations
            Map.of(
                "village-square", Map.of(
                    "arrival", "Village Square - arrival.",
                    "look", "Village Square - arrival.",
                    "blocked", "Village Square - blocked."
                ),
                "old-bookshop", Map.of("arrival", "The Bookshop - arrival.", "look", "The Bookshop - arrival."),
                "cafe", Map.of("arrival", "Every Half Café - arrival.", "look", "Every Half Café - arrival.")
            ),

            // characters, by the key `location/character`
            Map.of(
                "village-square/emma", characterTexts("Emma"),
                "cafe/emma", characterTexts("Emma"),
                "old-bookshop/alex", characterTexts("Alex"),
                "garden/liam", Map.of("assist", "Liam - help.")
            ),

            // items
            Map.of(
                "notice-board", Map.of("examine", "Notice Board - examine.", "use", "Notice Board - use."),
                "old-journal", Map.of(
                    "examine", "The Mysterious Journal - examine.",
                    "use", "The Mysterious Journal - use."
                )
            )
        );
    }
}
