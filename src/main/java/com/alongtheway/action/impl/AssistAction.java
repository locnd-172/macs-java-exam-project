package com.alongtheway.action.impl;

import com.alongtheway.action.Action;
import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.narrative.NarrativeContent;
import com.alongtheway.domain.world.Character;
import com.alongtheway.domain.world.Location;
import com.alongtheway.domain.world.LocationTask;
import com.alongtheway.parser.Command;

/**
 * Handles the assist command.
 */
public class AssistAction implements Action {
    private static final String OBSERVED_ACTION = "assist";

    /**
     * Command received from the player.
     */
    private final Command command;

    /**
     * Narrative content used to generate character responses.
     */
    private final NarrativeContent content;

    /**
     * Creates an assist action for a command.
     *
     * @param command the command containing the character
     * @param content the story texts to show
     */
    public AssistAction(Command command, NarrativeContent content) {
        this.command = command;
        this.content = content;
    }

    /**
     * Executes the assist command.
     * Checks if the target character is at the player's current location.
     * If found, it displays the response and records the action.
     *
     * @param session the current game session
     */
    @Override
    public void execute(GameSession session) {
        String target = command.getTarget();
        if (target == null || target.isBlank()) {
            session.respond(GameConstants.Messages.ASSIST_TARGET_REQUIRED);
            return;
        }

        Location location = session.getPlayer().getLocation();
        Character character = location.findCharacter(target);
        if (character == null) {
            session.respond(GameConstants.Messages.ASSIST_CHARACTER_NOT_FOUND);
            return;
        }

        LocationTask task = location.getTask();
        if (task != null && task.getCharacterId().equals(character.getCharacterId())) {
            if (task.isComplete(session)) {
                session.respond(String.format(GameConstants.Messages.ASSIST_ALREADY_COMPLETE, character.getName()));
                return;
            }
            if (!task.isReady(session)) {
                session.respond(GameConstants.Messages.ASSIST_NOT_READY);
                return;
            }
        }

        session.respond(content.message(location, character, null, OBSERVED_ACTION));
        session.observe(OBSERVED_ACTION, character.getCharacterId());
    }
}
