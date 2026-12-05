package com.alongtheway.repository;

import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.world.*;
import com.alongtheway.domain.world.Character;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.IOException;

import static com.alongtheway.repository.JsonUtils.*;

/**
 * Loads the game world, including its locations, characters, items, and links.
 */
public class WorldRepository {

    // Root node containing the world data loaded from JSON.
    private final JsonNode root;

    // JSON key for the list of locations.
    private static final String LOCATIONS = "locations";

    // JSON key for the characters inside a location.
    private static final String CHARACTERS = "characters";

    // JSON key for the items inside a location.
    private static final String ITEMS = "items";

    // JSON key for an entity's unique identifier.
    private static final String ID = "id";

    // JSON key for an entity's name.
    private static final String NAME = "name";

    // JSON key containing the links between locations.
    private static final String LINKS = "links";

    // JSON key containing alternative names for an entity.
    private static final String ALIASES = "aliases";

    // JSON key indicating whether a location is the starting location.
    private static final String IS_START = "is_start";

    // JSON key indicating whether a location is an exit.
    private static final String IS_EXIT = "is_exit";

    // JSON key indicating whether an item is fixed in its location.
    private static final String FIXED = "fixed";

    /**
     * Reads the world file.
     *
     * @throws IOException if the file is missing or is not valid JSON
     */
    public WorldRepository() throws IOException {
        this.root = JsonUtils.read(GameConstants.Resources.WORLD);
    }

    /**
     * Builds world for the game.
     *
     * @return the world with its locations linked
     */
    public World load() {
        World world = new World();

        readLocations(world);
        linkLocations(world);

        world.setStartingLocation(findStartingLocation(world));

        return world;
    }

    /**
     * Finds location with starting flag as true.
     *
     * @param world the world containing locations
     * @return the starting location, or null
     */
    private Location findStartingLocation(World world) {
        return world.getLocations().values().stream()
                    .filter(loc -> loc.isStart())
                    .findFirst()
                    .orElse(null);
    }

    /**
     * Builds location with the characters and items inside it.
     *
     * @param world the world to add entities to
     */
    private void readLocations(World world) {
        for (JsonNode node : root.path(LOCATIONS)) {
            Location location = new Location(
                text(node, ID),
                text(node, NAME),
                null,
                texts(node.path(ALIASES))
            );
            location.setStart(bool(node, IS_START));
            location.setExit(bool(node, IS_EXIT));
            world.addLocation(location);

            for (JsonNode characterNode : node.path(CHARACTERS)) {
                location.addCharacter(readCharacter(characterNode));
            }

            for (JsonNode itemNode : node.path(ITEMS)) {
                location.addItem(readItem(itemNode));
            }
        }
    }

    /**
     * Links the locations to each other, in both directions.
     *
     * @param world the world whose locations are built
     */
    private void linkLocations(World world) {
        for (JsonNode node : root.path(LOCATIONS)) {
            Location from = world.getLocationById(text(node, ID));

            textMap(node.path(LINKS)).forEach(
                (directionText, locationId) -> {
                    Direction direction = Direction.fromText(directionText);
                    Location to = world.getLocationById(locationId);

                    if (direction != null && to != null) {
                        from.addLink(direction, to);
                        to.addLink(direction.opposite(), from);
                    }
                });
        }
    }

    /**
     * Builds a character from its entry.
     *
     * @param node the entry of the character
     * @return the character
     */
    private Character readCharacter(JsonNode node) {
        return new Character(
            text(node, ID),
            text(node, NAME),
            null,
            texts(node.path(ALIASES))
        );
    }

    /**
     * Builds an item from its entry.
     *
     * @param node the entry of the item
     * @return the item
     */
    private Item readItem(JsonNode node) {
        Item item = new Item(
            text(node, ID),
            text(node, NAME),
            texts(node.path(ALIASES))
        );
        item.setFixed(bool(node, FIXED));
        return item;
    }
}