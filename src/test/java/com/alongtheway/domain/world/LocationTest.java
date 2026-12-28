package com.alongtheway.domain.world;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LocationTest {
    private Location square;
    private Location cafe;
    private Location bookshop;

    @BeforeEach
    void setUp() {
        square = new Location("village-square", "village square", List.of());
        cafe = new Location("cafe", "café", List.of());
        bookshop = new Location("old-bookshop", "old bookshop", List.of());
    }

    @Test
    void testStartAndExit() {
        assertFalse(square.isStart());
        assertFalse(square.isExit());

        square.setStart(true);
        cafe.setExit(true);

        assertTrue(square.isStart());
        assertTrue(cafe.isExit());
        assertFalse(cafe.isStart());
    }

    @Test
    void testLinks() {
        square.addLink(null, cafe);
        square.addLink(Direction.EAST, null);
        square.addLink(Direction.EAST, square);
        square.addLink(Direction.EAST, cafe);
        square.addLink(Direction.NORTH, cafe);

        assertSame(cafe, square.getLinkTo(cafe).getDestination());
        assertNull(square.getLinkTo(square));
        assertSame(cafe, square.getLink(Direction.EAST).getDestination());
        assertSame(cafe, square.getLink(Direction.NORTH).getDestination());
    }

    @Test
    void testLinkByDirection() {
        square.addLink(Direction.NORTH, cafe);
        square.addLink(Direction.SOUTHWEST, bookshop);

        assertSame(cafe, square.getLink(Direction.NORTH).getDestination());
        assertSame(bookshop, square.getLink(Direction.SOUTHWEST).getDestination());
        assertNull(square.getLink(Direction.EAST));
        assertNull(square.getLink(null));
    }

    @Test
    void testOneDirectionOneLink() {
        square.addLink(Direction.EAST, cafe);
        square.addLink(Direction.EAST, bookshop);

        assertSame(bookshop, square.getLink(Direction.EAST).getDestination());
        assertNull(square.getLinkTo(cafe));
    }

    @Test
    void testCharacterAndItemLookup() {
        Character ada = new Character("ada", "Ada", List.of("bookseller"));
        Item journal = new Item("village-journal", "village journal", List.of("shared journal"));

        bookshop.addCharacter(ada);
        bookshop.addItem(journal);

        assertSame(ada, bookshop.findCharacter("bookseller"));
        assertSame(journal, bookshop.findItem("shared journal"));

        assertNull(bookshop.findCharacter("Thomas"));
        assertNull(bookshop.findItem("photograph"));
    }
}
