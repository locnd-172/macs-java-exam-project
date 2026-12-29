package com.alongtheway.domain.world;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CharacterTest {

    @Test
    void testNameMatch() {
        Character character = new Character("ada", "Ada", List.of("bookseller"));
        assertTrue(character.matches("  ADA!!!  "));
        assertTrue(character.matches("talk to Ada"));
        assertFalse(character.matches("ad"));
        assertFalse(character.matches("madam"));
    }

    @Test
    void testAliasMatch() {
        Character character = new Character("ada", "Ada",
                                            List.of("BookShop   Owner!", "BOOKSELLER", "Keeper of the old shop")
        );
        assertTrue(character.matches("  THE bookshop-owner!! "));
        assertTrue(character.matches("bookseller"));
        assertTrue(character.matches("talk to the keeper of the old shop"));
        assertTrue(character.matches("OLD-SHOP"));
        assertFalse(character.matches("booksellers"));
    }

    @Test
    void testPartialAlias() {
        Character character = new Character("ada", "Ada", List.of("the shop owner"));
        assertTrue(character.matches("shop owner"));
        assertTrue(character.matches("talk to the shop owner"));
        assertFalse(character.matches("shop own"));
    }

    @Test
    void testInvalidQuery() {
        Character character = new Character("ada", "Ada", List.of("bookseller"));
        assertFalse(character.matches("  "));
        assertFalse(character.matches("!!!"));
        assertFalse(character.matches("Thomas"));
    }
}
