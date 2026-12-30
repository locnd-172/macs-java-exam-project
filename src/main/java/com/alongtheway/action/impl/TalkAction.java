package com.alongtheway.action.impl;

import com.alongtheway.action.Action;
import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.narrative.NarrativeContent;
import com.alongtheway.domain.world.Character;
import com.alongtheway.domain.world.Location;
import com.alongtheway.parser.Command;

/**
 * Handles talking to characters in the current location.
 */
public class TalkAction implements Action {
    private static final String OBSERVED_ACTION = "talk";

    /**
     * Command entered by the player containing the character and topic.
     */
    private final Command command;

    /**
     * Narrative content used to generate the character's response.
     */
    private final NarrativeContent content;

    /**
     * Creates a talk action for a command.
     *
     * @param command the command
     * @param content the story texts to show
     */
    public TalkAction(Command command, NarrativeContent content) {
        this.command = command;
        this.content = content;
    }

    /**
     * Executes the talk command.
     * Checks the target and finds the character at the current location.
     * If the character is found, displays the response and records the action.
     *
     * @param session the current game session
     */
    @Override
    public void execute(GameSession session) {
        String target = command.getTarget();
        if (target == null || target.isBlank()) {
            session.respond(GameConstants.Messages.TALK_TARGET_REQUIRED);
            return;
        }

        String[] parts = target.trim().split(GameConstants.Commands.TALK_TOPIC_SEPARATOR, 2);

        String characterQuery = parts[0].trim();
        String topic = parts.length > 1 ? parts[1].trim() : GameConstants.Text.EMPTY;

        if (characterQuery.isBlank()) {
            session.respond(topic.isBlank()
                            ? GameConstants.Messages.TALK_GENERAL_RESPONSE
                            : String.format(GameConstants.Messages.TALK_RESPONSE_WITH_TOPIC_NO_CHARACTER, topic));
            return;
        }

        Location location = session.getPlayer().getLocation();
        Character character = location.findCharacter(characterQuery);
        if (character == null) {
            session.respond(GameConstants.Messages.TALK_CHARACTER_NOT_FOUND);
            return;
        }

        String key = topic.isBlank() ? NarrativeContent.ENCOUNTER : NarrativeContent.DEFAULT;
        session.respond(content.message(location, character, key));
        session.observe(OBSERVED_ACTION, character.getCharacterId());
    }
}