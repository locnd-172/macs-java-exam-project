package com.alongtheway.repository;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.condition.Condition;
import com.alongtheway.domain.condition.ObservedCondition;
import com.alongtheway.domain.condition.TaskCompletedCondition;
import com.alongtheway.domain.narrative.JournalEntry;
import com.alongtheway.domain.world.Character;
import com.alongtheway.domain.world.Direction;
import com.alongtheway.domain.world.Item;
import com.alongtheway.domain.world.Location;
import com.alongtheway.domain.world.LocationTask;
import com.alongtheway.domain.world.World;
import static com.alongtheway.repository.JsonUtils.bool;
import static com.alongtheway.repository.JsonUtils.text;
import static com.alongtheway.repository.JsonUtils.texts;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Loads the game world, including its locations, characters, items, and links.
 *
 * <p>Reads the JSON with the external library Jackson.
 */
public class WorldRepository {

    /**
     * Root node containing the world data loaded from JSON.
     */
    private final JsonNode root;
    private static final String LOCATIONS = "locations";
    private static final String CHARACTERS = "characters";
    private static final String ITEMS = "items";
    private static final String ID = "id";
    private static final String NAME = "name";
    private static final String LINKS = "links";
    private static final String TO = "to";
    private static final String REQUIRES = "requires";
    private static final String OBSERVED = "observed";
    private static final String TASK_COMPLETED = "task_completed";
    private static final String ALIASES = "aliases";
    private static final String IS_START = "is_start";
    private static final String IS_EXIT = "is_exit";
    private static final String FIXED = "fixed";
    private static final String USABLE = "usable";
    private static final String TASK = "task";
    private static final String CHARACTER = "character";
    private static final String RESOLVES = "resolves";
    private static final String TASK_REQUIRES = "requires";

    /**
     * Reads the world file.
     *
     * @throws IOException if the file is missing or is not valid JSON
     */
    public WorldRepository() throws IOException {
        this(GameConstants.Resources.WORLD);
    }

    /**
     * Reads a file from a path.
     *
     * @param resource the path of the JSON file
     * @throws IOException if the file is missing or is not valid JSON
     */
    public WorldRepository(String resource) throws IOException {
        this.root = JsonUtils.read(resource);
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
                texts(node.path(ALIASES))
            );
            location.setStart(bool(node, IS_START));
            location.setExit(bool(node, IS_EXIT));
            addLocationTask(location, node.path(TASK));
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
     * Adds task to a location.
     *
     * @param location the location to update
     * @param task the task configuration
     */
    private void addLocationTask(Location location, JsonNode task) {
        if (task.isObject()) {
            location.setTask(new LocationTask(
                text(task, CHARACTER),
                keys(location, task.path(RESOLVES)),
                keys(location, task.path(TASK_REQUIRES))
            ));
        }
    }

    /**
     * Builds the keys of a task's actions in a location.
     *
     * @param location the location of the task
     * @param actions  the `action/target` array
     * @return the keys, as `location/action/target`
     */
    private List<String> keys(Location location, JsonNode actions) {
        return texts(actions).stream()
                             .map(action -> JournalEntry.key(location.getLocationId(), action))
                             .toList();
    }

    /**
     * Links the locations to each other, in both directions.
     * A link is an object with `to` and, if it has conditions (via `requires`).
     * The way back is added without conditions, unless a link is already written in that direction.
     *
     * @param world the world whose locations are built
     */
    private void linkLocations(World world) {
        for (JsonNode node : root.path(LOCATIONS)) {
            Location from = world.getLocationById(text(node, ID));

            for (Map.Entry<String, JsonNode> link : node.path(LINKS).properties()) {
                Direction direction = Direction.fromText(link.getKey());
                Location to = world.getLocationById(text(link.getValue(), TO));

                if (direction != null && to != null) {
                    from.addLink(direction, to, readConditions(link.getValue().path(REQUIRES)));

                    if (to.getLink(direction.opposite()) == null) {
                        to.addLink(direction.opposite(), from);
                    }
                }
            }
        }
    }

    /**
     * Builds the conditions of a link.
     *
     * @param requires the `requires` object of the link
     * @return the conditions, or an empty list
     */
    private List<Condition> readConditions(JsonNode requires) {
        List<Condition> conditions = new ArrayList<>();

        if (bool(requires, TASK_COMPLETED)) {
            conditions.add(new TaskCompletedCondition());
        }
        for (String key : texts(requires.path(OBSERVED))) {
            conditions.add(new ObservedCondition(key));
        }
        return conditions;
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
        item.setUsable(bool(node, USABLE));
        return item;
    }
}
