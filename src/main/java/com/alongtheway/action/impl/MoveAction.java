package com.alongtheway.action.impl;

import com.alongtheway.action.Action;
import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.player.Player;
import com.alongtheway.domain.world.Direction;
import com.alongtheway.domain.world.Location;
import com.alongtheway.domain.narrative.NarrativeContent;
import com.alongtheway.parser.Command;

public class MoveAction implements Action {
    private final Command command;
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
