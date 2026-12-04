package com.alongtheway.config.constants;

/**
 * Contains the messages displayed to the player during the game.
 */
public abstract class MessageConstants {

    /**
     * Prevents creating instances of this class.
     */
    protected MessageConstants() {
    }

    /**
     * Default message used when no specific narration is available.
     */
    public static final String GENERIC_NARRATION = "A quiet moment passes.";

    /**
     * Error message shown when a resource cannot be found.
     */
    public static final String ERROR_RESOURCE_NOT_FOUND = "Could not find %s.";
    /**
     * Error message shown when the game fails to start.
     */
    public static final String STARTUP_FAILED = "The game could not start: %s";

    /**
     * Input prompt displayed to the player.
     */
    public static final String PROMPT = "> ";
    /**
     * Main menu options.
     */
    public static final String MENU = """
        Main menu:
          new game
          load game
          quit""";
    /**
     * Message shown when the player enters an unknown menu option.
     */
    public static final String MENU_UNKNOWN = "I don't understand that. Please choose one of the options.";
    /**
     * Message asking the player to enter their name.
     */
    public static final String ASK_NAME = "What is your name?";
    /**
     * Message shown when the player leaves the game.
     */
    public static final String LEFT_GAME = "You leave the game.";
    /**
     * Message shown when the player's input is not recognised.
     */
    public static final String UNKNOWN_INPUT = "I don't understand that. Type 'help' to see what you can do.";
    /**
     * Goodbye message.
     */
    public static final String GOODBYE = "Goodbye.";
    /**
     * Prompt shown when the game is finished.
     */
    public static final String FINISH_PROMPT = "<Enter> to return to main menu.";

    /**
     * Message shown when the requested destination cannot be found.
     */
    public static final String MOVE_UNKNOWN = "You don't see a way to go there.";
    /**
     * Message shown when the player is already at the destination.
     */
    public static final String MOVE_ALREADY_THERE = "You are already here.";
    /**
     * Message shown when the destination is not connected to the current location.
     */
    public static final String MOVE_BLOCKED = "You can't reach that place from here.";

    /**
     * Message asking which character the player wants to talk to.
     */
    public static final String TALK_TARGET_REQUIRED = "Who would you like to communicate?";
    /**
     * Message shown when the requested character is not at the current location.
     */
    public static final String TALK_CHARACTER_NOT_FOUND = "There is no one here by that name.";
    /**
     * Default response when the player talks without a specific topic.
     */
    public static final String TALK_GENERAL_RESPONSE = "You speak into the silence.";
    /**
     * Response used when the player asks about a topic but no character is found.
     */
    public static final String TALK_RESPONSE_WITH_TOPIC_NO_CHARACTER = "You asked about %s.";

    /**
     * Message asking which item the player wants to use.
     */
    public static final String USE_TARGET_REQUIRED = "What would you like to use?";
    /**
     * Message shown when the item is not in the player's inventory.
     */
    public static final String USE_ITEM_NOT_FOUND = "You are not carrying anything by that name.";

    /**
     * Message asking which character the player wants to help.
     */
    public static final String ASSIST_TARGET_REQUIRED = "Who would you like to help?";
    /**
     * Message shown when the requested character is not at the current location.
     */
    public static final String ASSIST_CHARACTER_NOT_FOUND = "No one here goes by that name.";

    /**
     * Lists the commands available to the player.
     */
    public static final String HELP_COMMANDS = """
        You can try commands such as:
          go to <place>               e.g. go to the cafe
          go <direction>              e.g. go north, go south-east
          look                        e.g. look, look around
          examine <thing or person>   e.g. examine notice board
          talk to <person>            e.g. talk to Emma about the journal
          help <person>               e.g. help the gardener
          take <item>                 e.g. take journal
          drop <item>                 e.g. drop journal
          use <item>                  e.g. use old key
          journal                     e.g. journal
          inventory                   e.g. inventory, i
          quit                        leaves the game for the main menu, e.g. quit, exit
          help                        shows this list""";

    /**
     * Message shown when the examine target cannot be found.
     */
    public static final String EXAMINE_TARGET_NOT_FOUND = "There's no such item here!";

    /**
     * Message shown when the player's inventory is empty.
     */
    public static final String INVENTORY_EMPTY = "You are not carrying anything.";
    /**
     * Message used to display the items in the player's inventory.
     */
    public static final String INVENTORY_LIST = "You are carrying: %s.";

    /**
     * Message asking which item the player wants to pick up.
     */
    public static final String TAKE_TARGET_REQUIRED = "What would you like to pick up?";
    /**
     * Message shown when the item cannot be found at the current location.
     */
    public static final String TAKE_ITEM_NOT_FOUND = "There is no such item here.";
    /**
     * Message shown after the player successfully picks up an item.
     */
    public static final String TAKE_SUCCESS = "You picked up the %s.";
    /**
     * Message shown when the player's inventory is full.
     */
    public static final String TAKE_BAG_FULL = "Your bag is full. Drop something first.";

    /**
     * Message asking which item the player wants to drop.
     */
    public static final String DROP_TARGET_REQUIRED = "What would you like to drop?";
    /**
     * Message shown when the item is not in the player's inventory.
     */
    public static final String DROP_ITEM_NOT_FOUND = "You are not carrying anything by that name.";
    /**
     * Message shown after the player successfully drops an item.
     */
    public static final String DROP_SUCCESS = "You dropped the %s.";

}