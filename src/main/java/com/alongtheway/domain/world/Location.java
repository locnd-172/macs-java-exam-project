package com.alongtheway.domain.world;

import com.alongtheway.domain.condition.Condition;
import com.alongtheway.util.TextUtils;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a location in the game.
 * Stores its details, exits, characters, and items.
 */
public class Location {

    /**
     * Unique identifier of the location.
     */
    private final String locationId;

    /**
     * Name of the location.
     */
    private String name;

    /**
     * Alternative names used to identify the location.
     */
    private List<String> aliases = new ArrayList<>();

    /**
     * Links to other locations, one in each direction.
     */
    private Map<Direction, Link> links = new EnumMap<>(Direction.class);

    /**
     * Characters currently present at this location.
     */
    private List<Character> characters = new ArrayList<>();

    /**
     * Items currently available at this location.
     */
    private List<Item> items = new ArrayList<>();

    /**
     * Indicates whether this is the starting location of the game.
     */
    private boolean isStart;

    /**
     * Indicates whether this location is an exit from the game.
     */
    private boolean isExit;

    private LocationTask task;

    public LocationTask getTask() {
        return task;
    }

    public void setTask(LocationTask task) {
        this.task = task;
    }

    /**
     * Creates a location.
     *
     * @param locationId the location's stable ID
     * @param name       the location's name
     * @param aliases    alternate names used to identify the location
     */
    public Location(String locationId, String name, List<String> aliases) {
        this.locationId = locationId;
        this.name = name;
        if (aliases != null)
            this.aliases.addAll(aliases);
    }

    /**
     * Returns the location's ID.
     *
     * @return the location ID
     */
    public String getLocationId() {
        return locationId;
    }

    /**
     * Returns location's name.
     *
     * @return the location's name
     */
    public String getName() {
        return name;
    }

    /**
     * Checks whether this is the starting location.
     *
     * @return true if this is the starting location
     */
    public boolean isStart() {
        return isStart;
    }

    /**
     * Sets whether this is the starting location.
     *
     * @param start true if this is the starting location
     */
    public void setStart(boolean start) {
        this.isStart = start;
    }

    /**
     * Checks whether this is an exit location.
     *
     * @return true if this is an exit location
     */
    public boolean isExit() {
        return isExit;
    }

    /**
     * Sets whether this is an exit location.
     *
     * @param exit true if this is an exit location
     */
    public void setExit(boolean exit) {
        this.isExit = exit;
    }

    /**
     * Adds a character unless it is null or already attached to this location.
     *
     * @param character the character to add
     */
    public void addCharacter(Character character) {
        if (character != null && !characters.contains(character)) {
            this.characters.add(character);
        }
    }

    /**
     * Finds the first attached character whose name or alias matches the query.
     *
     * @param query the character name or alias to search for
     * @return the matching character
     */
    public Character findCharacter(String query) {
        return characters.stream().filter(character -> character.match(query)).findFirst().orElse(null);
    }

    /**
     * Adds an item unless it is null or already attached to this location.
     *
     * @param item the item to add
     */
    public void addItem(Item item) {
        if (item != null && !items.contains(item)) {
            this.items.add(item);
        }
    }

    /**
     * Removes an item from this location.
     *
     * @param item the item to remove
     * @return true if the item was removed, otherwise false
     */
    public boolean removeItem(Item item) {
        if (item == null) {
            return false;
        }

        return items.remove(item);
    }

    /**
     * Finds the first attached item whose name or alias matches the query.
     *
     * @param name the item name or alias to search for
     * @return the matching item
     */
    public Item findItem(String name) {
        return items.stream().filter(item -> item.match(name)).findFirst().orElse(null);
    }

    /**
     * Adds a link to another location that is always open (one-directional).
     * A link already in that direction is replaced.
     *
     * @param direction the direction of the link
     * @param adjacency the location the link leads to
     */
    public void addLink(Direction direction, Location adjacency) {
        addLink(direction, adjacency, List.of());
    }

    /**
     * Adds a link to another location (one-directional).
     * A link already in that direction is replaced.
     *
     * @param direction  the direction of the link
     * @param adjacency  the location the link leads to
     * @param conditions the conditions of the link
     */
    public void addLink(Direction direction, Location adjacency, List<Condition> conditions) {
        if (direction != null && adjacency != null && adjacency != this) {
            this.links.put(direction, new Link(adjacency, conditions));
        }
    }

    /**
     * Removes every link that leads to the given location.
     *
     * @param adjacency the linked location to remove
     */
    public void removeLink(Location adjacency) {
        this.links.values().removeIf(link -> link.getDestination().equals(adjacency));
    }

    /**
     * Returns the links of this location.
     *
     * @return an unmodifiable list of the links
     */
    public List<Link> getLinks() {
        return List.copyOf(links.values());
    }

    /**
     * Returns the link in the given direction.
     *
     * @param direction the compass direction
     * @return the link, or null if there is none
     */
    public Link getLink(Direction direction) {
        return links.get(direction);
    }

    /**
     * Returns the link that leads to another location.
     *
     * @param otherLocation the location the link leads to
     * @return the link, or null if there is none
     */
    public Link getLinkTo(Location otherLocation) {
        return links.values().stream().filter(link -> link.getDestination().equals(otherLocation)).findFirst().orElse(
            null);
    }

    /**
     * Checks whether this location has a direct link to another location.
     *
     * @param otherLocation the location to check
     * @return {@code true} if a direct link exists
     */
    public boolean hasLink(Location otherLocation) {
        return getLinkTo(otherLocation) != null;
    }

    /**
     * Checks whether the query matches the location's name or an alias.
     *
     * @param query the text to match
     * @return true if the name or an alias matches
     */
    public boolean match(String query) {
        List<String> candidates = new ArrayList<>();
        candidates.add(name);
        candidates.addAll(aliases);
        return TextUtils.match(query, candidates);
    }
}
