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

    public static final String GENERIC_NARRATION = "A quiet moment passes.";

    public static final String ERROR_RESOURCE_NOT_FOUND = "Could not find %s.";
    public static final String STARTUP_FAILED = "The game could not start: %s";

    public static final String PROMPT = "> ";
    public static final String MENU = """
        Main menu:
          new game
          quit""";
    public static final String MENU_UNKNOWN = "I don't understand that. Please choose one of the options.";
    public static final String ASK_NAME = "What is your name?";
    public static final String LEFT_GAME = "You leave the game.";
    public static final String UNKNOWN_INPUT = "I don't understand that. Type 'help' to see what you can do.";
    public static final String GOODBYE = "Goodbye.";
    public static final String FINISH_PROMPT = "<Enter> to return to main menu.";
    public static final String JOURNAL_REFLECTION_INTRO = "Looking back on your choices:";

    public static final String MOVE_UNKNOWN = "You don't see a way to go there.";
    public static final String MOVE_ALREADY_THERE = "You are already here.";
    public static final String MOVE_BLOCKED = "You can't reach that place from here.";

    public static final String TALK_TARGET_REQUIRED = "Who would you like to communicate?";
    public static final String TALK_CHARACTER_NOT_FOUND = "There is no one here by that name.";
    public static final String TALK_GENERAL_RESPONSE = "You speak into the silence.";
    public static final String TALK_RESPONSE_WITH_TOPIC_NO_CHARACTER = "You asked about %s.";

    public static final String USE_TARGET_REQUIRED = "What would you like to use?";
    public static final String USE_ITEM_NOT_FOUND = "You are not carrying anything by that name.";
    public static final String USE_FIXED = "That cannot be used like that.";

    public static final String ASSIST_TARGET_REQUIRED = "Who would you like to help?";
    public static final String ASSIST_CHARACTER_NOT_FOUND = "No one here goes by that name.";

    public static final String HELP_COMMANDS = """
        You can try commands such as:
          go to <place>               e.g. go to the crossroads
          go <direction>              e.g. go north, go south-east
          look                        e.g. look, look around
          examine <thing or person>   e.g. examine rope
          talk to <person>            e.g. talk to Daniel
          help <person>               e.g. help Daniel
          take <item>                 e.g. take rope
          drop <item>                 e.g. drop rope
          use <item>                  e.g. use binoculars
          journal                     e.g. journal
          inventory                   e.g. inventory, i
          quit                        leaves the game for the main menu, e.g. quit, exit
          help                        shows this list""";

    public static final String EXAMINE_TARGET_NOT_FOUND = "There's no such item here!";

    public static final String INVENTORY_EMPTY = "You are not carrying anything.";
    public static final String INVENTORY_LIST = "You are carrying: %s.";

    public static final String TAKE_TARGET_REQUIRED = "What would you like to pick up?";
    public static final String TAKE_ITEM_NOT_FOUND = "There is no such item here.";
    public static final String TAKE_SUCCESS = "You picked up the %s.";
    public static final String TAKE_BAG_FULL = "Your bag is full. Drop something first.";
    public static final String TAKE_FIXED = "You cannot take that.";

    public static final String DROP_TARGET_REQUIRED = "What would you like to drop?";
    public static final String DROP_ITEM_NOT_FOUND = "You are not carrying anything by that name.";
    public static final String DROP_SUCCESS = "You dropped the %s.";

}