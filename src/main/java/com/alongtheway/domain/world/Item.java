package com.alongtheway.domain.world;

import com.alongtheway.util.TextUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Represents an item that the player can find, examine, and carry.
 */
public class Item {

    /**
     * Unique identifier of the item.
     */
    private final String itemId;

    /**
     * Name of the item.
     */
    private String name;

    /**
     * Alternative names used to identify the item.
     */
    private List<String> aliases = new ArrayList<>();

    /**
     * Indicates whether the item stays in its location and cannot be picked up.
     */
    private boolean fixed;

    /** Indicates whether the player can use this item. */
    private boolean usable;

    /**
     * Creates an item with UUID as item's ID.
     *
     * @param name    the item's name
     * @param aliases alternate names used to identify the item
     */
    public Item(String name, List<String> aliases) {
        this(UUID.randomUUID().toString(), name, aliases);
    }

    /**
     * Creates an item.
     *
     * @param itemId  the item's ID
     * @param name    the item's name
     * @param aliases alternate names used to identify the item
     */
    public Item(String itemId, String name, List<String> aliases) {
        this.itemId = itemId;
        this.name = name;
        if (aliases != null)
            this.aliases.addAll(aliases);
    }

    /**
     * Gets the item's ID.
     *
     * @return the item's ID
     */
    public String getItemId() {
        return itemId;
    }

    /**
     * Gets the item's name.
     *
     * @return the item's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the item's name.
     *
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Checks whether the item stays where it is, so the player cannot pick it up.
     *
     * @return true if the item is fixed
     */
    public boolean isFixed() {
        return fixed;
    }

    /**
     * Sets whether the item stays where it is.
     *
     * @param fixed true if the player cannot pick the item up
     */
    public void setFixed(boolean fixed) {
        this.fixed = fixed;
    }

    /**
     * Checks whether the player can use this item.
     *
     * @return true if the item is usable
     */
    public boolean isUsable() {
        return usable;
    }

    /**
     * Sets whether the player can use this item.
     *
     * @param usable true if the item can be used
     */
    public void setUsable(boolean usable) {
        this.usable = usable;
    }

    /**
     * Matches the query against the item's name or aliases.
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
