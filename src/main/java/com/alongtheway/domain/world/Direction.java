package com.alongtheway.domain.world;

import com.alongtheway.config.GameConstants;
import com.alongtheway.util.TextUtils;

import java.util.Set;

/**
 * Defines the directions in which the player can move.
 */
public enum Direction {
    /**
     * North direction.
     */
    NORTH("north", "n"),
    /**
     * South direction.
     */
    SOUTH("south", "s"),
    /**
     * East direction.
     */
    EAST("east", "e"),
    /**
     * West direction.
     */
    WEST("west", "w"),
    /**
     * Northeast direction.
     */
    NORTHEAST("northeast", "north east", "ne"),
    /**
     * Northwest direction.
     */
    NORTHWEST("northwest", "north west", "nw"),
    /**
     * Southeast direction.
     */
    SOUTHEAST("southeast", "south east", "se"),
    /**
     * Southwest direction.
     */
    SOUTHWEST("southwest", "south west", "sw");

    private final Set<String> names;

    Direction(String... names) {
        this.names = Set.of(names);
    }

    /**
     * Returns the opposite direction.
     *
     * @return the opposite direction
     */
    public Direction opposite() {
        return switch (this) {
            case NORTH -> SOUTH;
            case SOUTH -> NORTH;
            case EAST -> WEST;
            case WEST -> EAST;
            case NORTHEAST -> SOUTHWEST;
            case SOUTHWEST -> NORTHEAST;
            case NORTHWEST -> SOUTHEAST;
            case SOUTHEAST -> NORTHWEST;
        };
    }

    /**
     * Finds the direction named by the text, ignoring filler words like "to" and "the".
     * "to the North-East" gives {@link #NORTHEAST}.
     *
     * @param text what the player typed after the verb
     * @return the direction, or null if the text is not only a direction
     */
    public static Direction fromText(String text) {
        String cleaned = TextUtils.normalize(text)
                                  .replaceAll(GameConstants.Commands.DIRECTION_FILLER_REGEX, GameConstants.Text.EMPTY)
                                  .trim();

        for (Direction direction : values()) {
            if (direction.names.contains(cleaned)) {
                return direction;
            }
        }
        return null;
    }
}