package com.alongtheway.config.constants;

import java.util.Set;

/**
 * Contains the words and patterns used to recognise player commands.
 */
public abstract class CommandConstants {

    /**
     * Prevents creating instances of this class.
     */
    protected CommandConstants() {
    }

    /**
     * Words used to recognise move commands.
     */
    public static final Set<String> MOVE_TOKENS = Set.of(
        "go", "move", "walk", "head", "enter", "visit", "travel", "return"
    );

    /**
     * Words used to recognise examine commands.
     */
    public static final Set<String> EXAMINE_TOKENS = Set.of(
        "look", "examine", "inspect", "read", "check", "view", "see", "observe"
    );

    /**
     * Targets used when the player wants to examine the current location.
     */
    public static final Set<String> EXAMINE_LOCATION_TARGETS = Set.of(
        "around", "here", "surroundings"
    );

    /**
     * Words used to recognise drop commands.
     */
    public static final Set<String> DROP_TOKENS = Set.of(
        "drop", "put", "throw"
    );

    /**
     * Words used to recognise talk commands.
     */
    public static final Set<String> TALK_TOKENS = Set.of(
        "talk", "speak", "chat", "ask"
    );

    /**
     * Separates a character's name from the topic in a talk command.
     */
    public static final String TALK_TOPIC_SEPARATOR = "(?i)about";

    /**
     * Words used to recognise use commands.
     */
    public static final Set<String> USE_TOKENS = Set.of(
        "use", "try"
    );

    /**
     * Words used to recognise assist commands.
     */
    public static final Set<String> ASSIST_TOKENS = Set.of(
        "offer", "support"
    );

    /**
     * Words used to recognise help commands.
     */
    public static final Set<String> HELP_TOKENS = Set.of(
        "help"
    );

    /**
     * Words used to recognise take commands.
     */
    public static final Set<String> TAKE_TOKENS = Set.of(
        "take", "get", "pick", "pickup", "collect"
    );

    /**
     * Words used to recognise journal commands.
     */
    public static final Set<String> JOURNAL_TOKENS = Set.of(
        "journal", "review"
    );

    /**
     * Words used to recognise inventory commands.
     */
    public static final Set<String> INVENTORY_TOKENS = Set.of(
        "inventory", "i"
    );

    /**
     * Words used to recognise quit commands.
     */
    public static final Set<String> QUIT_TOKENS = Set.of(
        "quit", "exit", "stop"
    );

    /**
     * Words used to recognise commands for starting a new game.
     */
    public static final Set<String> NEW_TOKENS = Set.of(
        "new", "start"
    );

    /**
     * Words used to recognise commands for loading a saved game.
     */
    public static final Set<String> LOAD_TOKENS = Set.of(
        "load", "resume"
    );

    /**
     * Removes common filler words before matching a movement direction.
     */
    public static final String DIRECTION_FILLER_REGEX = "\\b(to|the|toward|towards)\\b";

}