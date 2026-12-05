package com.alongtheway.action.impl;

import com.alongtheway.action.Action;
import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.narrative.NarrativeContent;
import com.alongtheway.domain.player.Inventory;
import com.alongtheway.domain.world.Character;
import com.alongtheway.domain.world.Item;
import com.alongtheway.domain.world.Location;
import com.alongtheway.parser.Command;
import com.alongtheway.util.TextUtils;

/**
 * Handles the examine command.
 */
public class ExamineAction implements Action {
    // Name of the action recorded in the player's observations.
    private static final String OBSERVED_ACTION = "examine";

    // Command received from the player containing the target to examine.
    private final Command command;
    // Narrative content used to generate descriptions.
    private final NarrativeContent content;

    /**
     * Creates an examine action for a command.
     *
     * @param command the command containing the target
     * @param content the story texts to show
     */
    public ExamineAction(Command command, NarrativeContent content) {
        this.command = command;
        this.content = content;
    }

    /**
     * Executes the examine command.
     * Shows information about the current location, an item, or a character.
     * Records the action when an item or character is examined.
     *
     * @param session the current game session
     */
    @Override
    public void execute(GameSession session) {
        String target = command.getTarget();
        Location location = session.getPlayer().getLocation();

        if (target == null
            || target.isBlank()
            || GameConstants.Commands.EXAMINE_LOCATION_TARGETS.contains(TextUtils.normalize(target))
        ) {
            session.respond(content.message(location, null, null, null));
            return;
        }

        // examine item in a location
        Item item = location.findItem(target);
        if (item != null) {
            session.respond(content.message(location, null, item, null));
            session.observe(OBSERVED_ACTION, item.getItemId(), content);
            return;
        }

        // examine item in player's inventory
        Inventory inventory = session.getPlayer().getInventory();
        item = inventory.findItem(target);
        if (item != null) {
            session.respond(content.message(location, null, item, null));
            session.observe(OBSERVED_ACTION, item.getItemId(), content);
            return;
        }

        // examine a character
        Character character = location.findCharacter(target);
        if (character != null) {
            session.respond(content.message(location, character, null, null));
            session.observe(OBSERVED_ACTION, character.getCharacterId(), content);
            return;
        }

        session.respond(GameConstants.Messages.EXAMINE_TARGET_NOT_FOUND);
    }
}