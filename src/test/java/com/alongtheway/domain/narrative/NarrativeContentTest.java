package com.alongtheway.domain.narrative;

import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.world.Character;
import com.alongtheway.domain.world.Item;
import com.alongtheway.domain.world.Location;
import com.alongtheway.fixture.TestNarration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NarrativeContentTest {
    private static final String GENERIC = GameConstants.Messages.GENERIC_NARRATION;

    private Location square;
    private Character emma;
    private Item board;

    private NarrativeContent content;

    @BeforeEach
    void setUp() throws IOException {
        square = new Location("village-square", "village square", List.of());
        emma = new Character("emma", "Emma", List.of());
        board = new Item("notice-board", "Notice Board", List.of());

        content = TestNarration.content();
    }

    @Test
    void testLocationAndItem() {
        assertEquals(
            "Village Square - arrival.",
            content.message(square, null)
        );
        assertEquals(
            "Notice Board - examine.",
            content.message(square, board, null)
        );

        // what is done with the item
        assertEquals(
            "Notice Board - use.",
            content.message(square, board, "use")
        );
        assertEquals(GENERIC, content.message(square, board, "eat"));
    }

    @Test
    void testCharacter() {
        // no topic
        assertEquals("Emma - encounter.", content.message(square, emma, null));
        assertEquals("Emma - encounter.", content.message(square, emma, " "));

        // looked up by response key
        assertEquals("Emma - default.", content.message(square, emma, NarrativeContent.DEFAULT));
        assertEquals(GENERIC, content.message(square, emma, "weather"));
    }

    @Test
    void testMissingContext() {
        // a character is found by its location, an item without a location by its ID
        assertEquals(GENERIC, content.message(null, emma, null));
        assertEquals("Notice Board - examine.", content.message(null, board, null));

        // unknown entities
        Location lost = new Location("lost", "lost", List.of());
        Character stranger = new Character("stranger", "Stranger", List.of());
        assertEquals(GENERIC, content.message(lost, null));
        assertEquals(GENERIC, content.message(lost, stranger, "journal"));
    }
}
