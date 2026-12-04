package com.alongtheway.parser;

import com.alongtheway.config.GameConstants;

/**
 * Defines the commands that the player can use in the game.
 */
public enum CommandVerb {
    /**
     * Moves the player to another location.
     */
    MOVE,
    /**
     * Examines a location, character, or item.
     */
    EXAMINE,
    /**
     * Picks up an item.
     */
    TAKE,
    /**
     * Drops an item from the inventory.
     */
    DROP,
    /**
     * Talks to a character.
     */
    TALK,
    /**
     * Uses an item from the inventory.
     */
    USE,
    /**
     * Asks a character for assistance.
     */
    ASSIST,
    /**
     * Displays help information.
     */
    HELP,
    /**
     * Displays the player's journal.
     */
    JOURNAL,
    /**
     * Displays the player's inventory.
     */
    INVENTORY,
    /**
     * Quits the game.
     */
    QUIT,
    /**
     * Represents an unrecognised command.
     */
    UNKNOWN;

    /**
     * Finds the command verb associated with an input token.
     *
     * @param token the first word of the command
     * @return the matching verb, or #UNKNOWN if the token is not detected
     */
    public static CommandVerb fromInputToken(String token) {
        if (token == null)
            return UNKNOWN;
        if (GameConstants.Commands.MOVE_TOKENS.contains(token))
            return MOVE;
        if (GameConstants.Commands.EXAMINE_TOKENS.contains(token))
            return EXAMINE;
        if (GameConstants.Commands.TAKE_TOKENS.contains(token))
            return TAKE;
        if (GameConstants.Commands.DROP_TOKENS.contains(token))
            return DROP;
        if (GameConstants.Commands.TALK_TOKENS.contains(token))
            return TALK;
        if (GameConstants.Commands.USE_TOKENS.contains(token))
            return USE;
        if (GameConstants.Commands.JOURNAL_TOKENS.contains(token))
            return JOURNAL;
        if (GameConstants.Commands.INVENTORY_TOKENS.contains(token))
            return INVENTORY;
        if (GameConstants.Commands.ASSIST_TOKENS.contains(token))
            return ASSIST;
        if (GameConstants.Commands.HELP_TOKENS.contains(token))
            return HELP;
        if (GameConstants.Commands.QUIT_TOKENS.contains(token))
            return QUIT;
        return UNKNOWN;
    }
}