package com.alongtheway.domain.narrative;

import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.world.Character;
import com.alongtheway.domain.world.Item;
import com.alongtheway.domain.world.Location;
import com.alongtheway.repository.NarrationRepository;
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
        // entities in world.json
        square = new Location("village-square", "village square", null, List.of());
        emma = new Character("emma", "Emma", "The cafe owner.", List.of());
        board = new Item("notice-board", "Notice Board", List.of());

        content = new NarrationRepository().load();
    }

    @Test
    void testLocationAndItem() {
        assertEquals(
            "Village Square - arrival.",
            content.message(square, null, null, null)
        );
        assertEquals(
            "Notice Board - examine.",
            content.message(square, null, board, null)
        );

        // what is done with the item
        assertEquals(
            "Notice Board - use.",
            content.message(square, null, board, "use")
        );
        assertEquals(GENERIC, content.message(square, null, board, "eat"));
    }

    @Test
    void testCharacter() {
        // no topic
        assertEquals("Emma - encounter.", content.message(square, emma, null, null));
        assertEquals("Emma - encounter.", content.message(square, emma, null, " "));

        // has topic
        assertEquals("Emma - journal.", content.message(square, emma, null, "journal"));
        assertEquals("Emma - journal.", content.message(square, emma, null, "the journal"));

        // default
        assertEquals("Emma - default.", content.message(square, emma, null, "weather"));

        // encounter and default are not topics
        assertEquals("Emma - default.", content.message(square, emma, null, "encounter"));
    }

    @Test
    void testMissingContext() {
        assertEquals(GENERIC, content.message(null, null, null, null));

        // character and item without a location
        assertEquals("Emma - encounter.", content.message(null, emma, null, null));
        assertEquals("Notice Board - examine.", content.message(null, null, board, null));

        // unknown entities
        Location lost = new Location("lost", "lost", null, List.of());
        Character stranger = new Character("stranger", "Stranger", null, List.of());
        assertEquals(GENERIC, content.message(lost, null, null, null));
        assertEquals(GENERIC, content.message(lost, stranger, null, "journal"));
    }
}
