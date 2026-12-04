package com.alongtheway.parser;

import com.alongtheway.config.GameConstants;

import java.util.Locale;

/**
 * Defines the options available in the main menu.
 */
public enum MenuOption {
    NEW_GAME,
    LOAD_GAME,
    QUIT,
    UNKNOWN;

    /**
     * Finds the menu option from the player's input.
     *
     * @param input what the player typed
     * @return the matching option, or {@link #UNKNOWN} if invalid
     */
    public static MenuOption fromInput(String input) {
        if (input == null || input.isBlank())
            return UNKNOWN;

        String token = input.trim().split(GameConstants.Text.WHITESPACE_REGEX, 2)[0].toLowerCase(Locale.ROOT);

        if (GameConstants.Commands.NEW_TOKENS.contains(token))
            return NEW_GAME;
        if (GameConstants.Commands.LOAD_TOKENS.contains(token))
            return LOAD_GAME;
        if (GameConstants.Commands.QUIT_TOKENS.contains(token))
            return QUIT;
        return UNKNOWN;
    }
}