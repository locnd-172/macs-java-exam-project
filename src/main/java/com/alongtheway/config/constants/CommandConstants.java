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

    public static final Set<String> MOVE_TOKENS = Set.of(
        "go", "move", "walk", "head", "enter", "visit", "travel", "return"
    );

    public static final Set<String> EXAMINE_TOKENS = Set.of(
        "look", "examine", "inspect", "read", "check", "view", "see", "observe"
    );

    public static final Set<String> EXAMINE_LOCATION_TARGETS = Set.of(
        "around", "here", "surroundings"
    );

    public static final Set<String> DROP_TOKENS = Set.of(
        "drop", "put", "throw"
    );

    public static final Set<String> TALK_TOKENS = Set.of(
        "talk", "speak", "chat", "ask"
    );

    public static final String TALK_TOPIC_SEPARATOR = "(?i)about";

    public static final Set<String> USE_TOKENS = Set.of(
        "use", "try"
    );

    public static final Set<String> ASSIST_TOKENS = Set.of(
        "offer", "support"
    );

    public static final Set<String> HELP_TOKENS = Set.of(
        "help"
    );

    public static final Set<String> TAKE_TOKENS = Set.of(
        "take", "get", "pick", "pickup", "collect"
    );

    public static final Set<String> JOURNAL_TOKENS = Set.of(
        "journal", "review"
    );

    public static final Set<String> INVENTORY_TOKENS = Set.of(
        "inventory", "i"
    );

    public static final Set<String> QUIT_TOKENS = Set.of(
        "quit", "exit", "stop"
    );

    public static final Set<String> NEW_TOKENS = Set.of(
        "new", "start"
    );

    public static final Set<String> LOAD_TOKENS = Set.of(
        "load", "resume"
    );

    public static final String DIRECTION_FILLER_REGEX = "\\b(to|the|toward|towards)\\b";

}