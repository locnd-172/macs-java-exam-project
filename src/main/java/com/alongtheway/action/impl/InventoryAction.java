package com.alongtheway.action.impl;

import com.alongtheway.action.Action;
import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.player.Inventory;
import com.alongtheway.domain.world.Item;

import static java.util.stream.Collectors.joining;

/**
 * Lists the items the player is carrying.
 */
public class InventoryAction implements Action {

    /**
     * Displays the items in the player's inventory.
     * Shows a message if the inventory is empty.
     *
     * @param session the current game session
     */
    @Override
    public void execute(GameSession session) {
        Inventory inventory = session.getPlayer().getInventory();

        if (inventory.isEmpty()) {
            session.respond(GameConstants.Messages.INVENTORY_EMPTY);
            return;
        }

        String names = inventory.getItems()
                                .stream()
                                .map(Item::getName)
                                .collect(joining(GameConstants.Text.LIST_SEPARATOR));

        session.respond(String.format(GameConstants.Messages.INVENTORY_LIST, names));
    }
}
