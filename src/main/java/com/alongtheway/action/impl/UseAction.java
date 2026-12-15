package com.alongtheway.action.impl;

import com.alongtheway.action.Action;
import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.narrative.NarrativeContent;
import com.alongtheway.domain.player.Inventory;
import com.alongtheway.domain.world.Item;
import com.alongtheway.domain.world.Location;
import com.alongtheway.parser.Command;

/**
 * Handles using an item from the player's inventory or the current location.
 */
public class UseAction implements Action {
    private static final String USE_TOPIC = "use";
    private static final String OBSERVED_ACTION = "use";

    /**
     * Command entered by the player containing the item to use.
     */
    private final Command command;

    /**
     * Narrative content used to generate the item's response.
     */
    private final NarrativeContent content;

    /**
     * Creates a use action for a command.
     *
     * @param command the command containing item
     * @param content the story texts to show
     */
    public UseAction(Command command, NarrativeContent content) {
        this.command = command;
        this.content = content;
    }

    /**
     * Executes the use command.
     * Looks for the item in the player's inventory, then in the current location.
     * A fixed item only gets a message.
     * Displays the corresponding response, and records the action afterwards.
     *
     * @param session the current game session
     */
    @Override
    public void execute(GameSession session) {
        String target = command.getTarget();
        if (target == null || target.isBlank()) {
            session.respond(GameConstants.Messages.USE_TARGET_REQUIRED);
            return;
        }

        Inventory inventory = session.getPlayer().getInventory();
        Location location = session.getPlayer().getLocation();

        // find item in inventory first, then in current location
        Item item = inventory.findItem(target);
        if (item == null) {
            item = location.findItem(target);
        }
        if (item == null) {
            session.respond(GameConstants.Messages.USE_ITEM_NOT_FOUND);
            return;
        }

        // a fixed item cannot be used, and nothing is recorded
        if (item.isFixed()) {
            session.respond(GameConstants.Messages.USE_FIXED);
            return;
        }

        session.respond(content.message(location, null, item, USE_TOPIC));
        session.observe(OBSERVED_ACTION, item.getItemId(), content);
    }
}