package com.alongtheway.config.constants;

public abstract class MessageConstants {
	protected MessageConstants() {
	}

	public static final String GENERIC_NARRATION = "A quiet moment passes.";

	public static final String ERROR_RESOURCE_NOT_FOUND = "Could not find %s.";

	public static final String MOVE_ARRIVAL = "You made your way to %s.";
	public static final String MOVE_UNKNOWN = "You don't see a way to go there.";
	public static final String MOVE_ALREADY_THERE = "You are already here.";
	public static final String MOVE_BLOCKED = "You can't reach that place from here.";

	public static final String TALK_TARGET_REQUIRED = "Who would you like to communicate?";
	public static final String TALK_CHARACTER_NOT_FOUND = "There is no one here by that name.";
	public static final String TALK_GENERAL_RESPONSE = "You speak into the silence.";
	public static final String TALK_RESPONSE = "%s share a thing with you.";
	public static final String TALK_RESPONSE_WITH_TOPIC = "%s share about %s.";
	public static final String TALK_RESPONSE_WITH_TOPIC_NO_CHARACTER = "You asked about %s.";

	public static final String USE_TARGET_REQUIRED = "What would you like to use?";
	public static final String USE_ITEM_NOT_FOUND = "You are not carrying anything by that name.";
	public static final String USE_RESPONSE = "You use the %s.";

	public static final String ASSIST_TARGET_REQUIRED = "Who would you like to help?";
	public static final String ASSIST_CHARACTER_NOT_FOUND = "No one here goes by that name.";
	public static final String ASSIST_RESPONSE = "You offer to help %s.";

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
		  help                        shows this list""";

	public static final String EXAMINE_TARGET_NOT_FOUND = "There's no such item here!";
	public static final String EXAMINE_DESCRIPTION_UNAVAILABLE = "There is nothing more to notice!";

	public static final String INVENTORY_EMPTY = "You are not carrying anything.";
	public static final String INVENTORY_LIST = "You are carrying: %s.";

	public static final String TAKE_TARGET_REQUIRED = "What would you like to pick up?";
	public static final String TAKE_ITEM_NOT_FOUND = "There is no such item here.";
	public static final String TAKE_SUCCESS = "You picked up the %s.";

	public static final String DROP_TARGET_REQUIRED = "What would you like to drop?";
	public static final String DROP_ITEM_NOT_FOUND = "You are not carrying anything by that name.";
	public static final String DROP_SUCCESS = "You dropped the %s.";

}
