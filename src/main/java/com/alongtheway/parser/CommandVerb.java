package com.alongtheway.parser;

import com.alongtheway.config.GameConstants;

/**
 * Defines the commands that the player can use in the game.
 */
public enum CommandVerb {
    MOVE,
    EXAMINE,
    TAKE,
    DROP,
    TALK,
    USE,
    ASSIST,
    HELP,
    JOURNAL,
    INVENTORY,
    QUIT,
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