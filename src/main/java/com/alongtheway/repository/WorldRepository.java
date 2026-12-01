package com.alongtheway.repository;

import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.world.Character;
import com.alongtheway.domain.world.Direction;
import com.alongtheway.domain.world.Item;
import com.alongtheway.domain.world.Location;
import com.alongtheway.domain.world.World;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.IOException;

import static com.alongtheway.repository.JsonUtils.bool;
import static com.alongtheway.repository.JsonUtils.text;
import static com.alongtheway.repository.JsonUtils.textMap;
import static com.alongtheway.repository.JsonUtils.texts;

public class WorldRepository {

    private final JsonNode root;

    private static final String LOCATIONS = "locations";
    private static final String CHARACTERS = "characters";
    private static final String ITEMS = "items";
    private static final String ID = "id";
    private static final String NAME = "name";
    private static final String LINKS = "links";
    private static final String ALIASES = "aliases";
    private static final String IS_START = "is_start";
    private static final String IS_EXIT = "is_exit";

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
                    .filter(loc -> loc.isStarting())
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
            location.setStarting(bool(node, IS_START));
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
        return new Item(
            text(node, ID),
            text(node, NAME),
            texts(node.path(ALIASES))
        );
    }
}
