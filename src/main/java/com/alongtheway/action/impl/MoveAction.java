package com.alongtheway.action.impl;

import com.alongtheway.action.Action;
import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.narrative.NarrativeContent;
import com.alongtheway.domain.player.Player;
import com.alongtheway.domain.world.Direction;
import com.alongtheway.domain.world.Location;
import com.alongtheway.parser.Command;

/**
 * Handles moving the player to another location.
 */
public class MoveAction implements Action {

    /**
     * Command entered by the player containing the destination.
     */
    private final Command command;

    /**
     * Narrative content used to display the arrival message.
     */
    private final NarrativeContent content;

    /**
     * Creates a move action for a command.
     *
     * @param command the command containing the destination
     * @param content the story texts to show
     */
    public MoveAction(Command command, NarrativeContent content) {
        this.command = command;
        this.content = content;
    }

    /**
     * Executes the move command.
     * Checks whether the destination exists and is connected to the
     * player's current location. If the move is valid, updates the
     * player's location and displays the arrival message.
     *
     * @param session the current game session
     */
    @Override
    public void execute(GameSession session) {
        String target = command.getTarget();
        Player player = session.getPlayer();

        Location current = player.getLocation();

        Direction direction = Direction.fromText(target);
        Location destination = direction != null

                               ? current.getLink(direction)
                               : session.getWorld().findLocation(target);

        if (destination == null) {
            session.respond(GameConstants.Messages.MOVE_UNKNOWN);
            return;
        }

        if (current.equals(destination)) {
            session.respond(GameConstants.Messages.MOVE_ALREADY_THERE);
            return;
        }

        if (!current.hasLink(destination)) {
            session.respond(GameConstants.Messages.MOVE_BLOCKED);
            return;
        }

        player.setLocation(destination);
        session.respond(content.message(destination, null, null, null));
    }
}