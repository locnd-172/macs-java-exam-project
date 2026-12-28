package com.alongtheway.config.constants;

/**
 * Contains the messages shown to the player.
 */
public abstract class MessageConstants {

    /**
     * Prevents creating instances of this class.
     */
    protected MessageConstants() {
    }

    public static final String GENERIC_NARRATION = "There's nothing more to learn from that here.";

    public static final String ERROR_RESOURCE_NOT_FOUND = "Could not find %s.";
    public static final String STARTUP_FAILED = "The game could not start: %s";

    public static final String PROMPT = "> ";
    public static final String WELCOME = "Welcome to %s!";
    public static final String MENU_INTRO = """
        A visitor's message leads you up the mountain.
        Explore the trail and find your way through.
        """;
    public static final String MENU = """
        Ready to start?
          new game (n)
          quit (q)""";
    public static final String MENU_UNKNOWN = "I don't understand that. Please choose one of the options.";
    public static final String ASK_NAME = "What is your name?";
    public static final String GREETING = "Welcome, {player}.";
    public static final String LEFT_GAME = "You leave the game.";
    public static final String UNKNOWN_INPUT = "I don't understand that. Type 'help' to see what you can do.";
    public static final String GOODBYE = "Goodbye.";
    public static final String FINISH_PROMPT = "<Enter> to return to main menu.";

    public static final String MOVE_UNKNOWN = "There's no route by that name or direction. Try 'look'?!";
    public static final String MOVE_ALREADY_THERE = "You are already here.";
    public static final String MOVE_BLOCKED = "You can't reach that place from here.";

    public static final String TALK_TARGET_REQUIRED = "Who would you like to talk to? Try 'talk to <person>'.";
    public static final String TALK_CHARACTER_NOT_FOUND = "There is no one here by that name.";
    public static final String TALK_GENERAL_RESPONSE = "Choose someone here to talk to.";
    public static final String TALK_RESPONSE_WITH_TOPIC_NO_CHARACTER = "Who would you like to ask about %s?";

    public static final String USE_TARGET_REQUIRED = "What would you like to use?";
    public static final String USE_ITEM_NOT_FOUND = "You don't have that item, and it isn't nearby.";
    public static final String USE_NOT_USABLE = "You can't use that directly. Try checking it for a clue.";

    public static final String ASSIST_ALREADY_COMPLETE = "You've already helped %s here.";
    public static final String ASSIST_READY = "You have enough information. Try 'help %s'.";
    public static final String ASSIST_NOT_READY = "Gather the information before acting.";
    public static final String JOURNAL_REFLECTION_INTRO = "{player}, looking back on your choices:";

    public static final String ASSIST_TARGET_REQUIRED = "Who would you like to help?";
    public static final String ASSIST_CHARACTER_NOT_FOUND = "No one here goes by that name.";
    public static final String HELP_COMMANDS = """
        You can try commands such as:
          look                        look around
          check <thing or person>     e.g. check map, check Daniel
          go to <place>               e.g. go to the crossroads
          go <direction>              e.g. go north, go south-east
          talk to <person>            e.g. talk to Daniel
          help <person>               offer help, e.g. help Daniel
          take / drop <item>          e.g. take / drop rope
          use/update <item>           e.g. update the guide, use binoculars
          inventory                   e.g. inventory, i
          quit                        leaves the game for the main menu, e.g. quit, exit
          help                        show available commands""";

    public static final String EXAMINE_TARGET_NOT_FOUND = "You don't see that here. Type 'look' to see what's nearby.";

    public static final String INVENTORY_EMPTY = "You are not carrying anything.";
    public static final String INVENTORY_LIST = "You are carrying: %s.";

    public static final String TAKE_TARGET_REQUIRED = "What would you like to pick up?";
    public static final String TAKE_ITEM_NOT_FOUND = "There is no such item here.";
    public static final String TAKE_SUCCESS = "You picked up the %s.";
    public static final String TAKE_BAG_FULL = "Your bag is full. Drop something first.";
    public static final String TAKE_FIXED = "That needs to stay here. You can still examine it.";

    public static final String DROP_TARGET_REQUIRED = "What would you like to drop?";
    public static final String DROP_ITEM_NOT_FOUND = "You are not carrying anything by that name.";
    public static final String DROP_SUCCESS = "You dropped the %s.";

}
