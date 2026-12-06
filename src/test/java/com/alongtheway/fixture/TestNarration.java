package com.alongtheway.fixture;

import com.alongtheway.domain.narrative.NarrativeContent;

import java.util.Map;

/**
 * Made-up narration used by the unit tests.
 */
public final class TestNarration {

    private TestNarration() {
    }

    public static NarrativeContent content() {
        return new NarrativeContent(
            "intro",
            "ending",

            // locations
            Map.of(
                "village-square", Map.of("arrival", "Village Square - arrival."),
                "old-bookshop", Map.of("arrival", "The Bookshop - arrival."),
                "cafe", Map.of("arrival", "Every Half Café - arrival.")
            ),

            // characters
            Map.of(
                "emma", Map.of(
                    "encounter", "Emma - encounter.",
                    "journal", "Emma - journal.",
                    "default", "Emma - default."
                ),
                "alex", Map.of(
                    "encounter", "Alex - encounter.",
                    "journal", "Alex - journal.",
                    "default", "Alex - default."
                ),
                "liam", Map.of("help", "Liam - help.")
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
