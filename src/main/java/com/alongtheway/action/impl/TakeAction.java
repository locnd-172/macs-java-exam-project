package com.alongtheway.action.impl;

import com.alongtheway.action.Action;
import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.narrative.NarrativeContent;
import com.alongtheway.domain.player.Player;
import com.alongtheway.domain.world.Item;
import com.alongtheway.domain.world.Location;
import com.alongtheway.parser.Command;

/**
 * Handles picking up items from the current location.
 */
public class TakeAction implements Action {
    private static final String OBSERVED_ACTION = "take";

    /**
     * Command entered by the player containing the item to pick up.
     */
    private final Command command;

    /**
     * Narrative content used to describe the item.
     */
    private final NarrativeContent content;

    /**
     * Creates a take action for a command.
     *
     * @param command the command containing the item to pick up
     * @param content the story texts to show
     */
    public TakeAction(Command command, NarrativeContent content) {
        this.command = command;
        this.content = content;
    }

    /**
     * Executes the take command.
     * Checks if the item is available and the player's inventory has space.
     * If both conditions are met, the item is added to the inventory
     * and removed from the current location, and its description is shown.
     *
     * @param session the current game session
     */
    @Override
    public void execute(GameSession session) {

        String target = command.getTarget();

        if (target == null || target.isBlank()) {
            session.respond(GameConstants.Messages.TAKE_TARGET_REQUIRED);
            return;
        }

        Player player = session.getPlayer();
        Location location = player.getLocation();

        // Find the item in the current location.
        Item item = location.findItem(target);

        if (item == null) {
            session.respond(GameConstants.Messages.TAKE_ITEM_NOT_FOUND);
            return;
        }

        if (item.isFixed()) {
            session.respond(GameConstants.Messages.TAKE_FIXED);
            return;
        }

        if (player.getInventory().isFull()) {
            session.respond(GameConstants.Messages.TAKE_BAG_FULL);
            return;
        }

        // Add the item to the player's inventory.
        if (!player.takeItem(item)) {
            session.respond(GameConstants.Messages.TAKE_ITEM_NOT_FOUND);
            return;
        }

        // Remove the item from the current location.
        location.removeItem(item);

        String response = String.format(
            GameConstants.Messages.TAKE_SUCCESS,
            item.getName()
        );

        session.respond(response
            + GameConstants.Text.NEW_LINE
            + content.message(location, item, null));
        session.observe(OBSERVED_ACTION, item.getItemId());
    }
}