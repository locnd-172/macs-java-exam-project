package com.alongtheway.domain.player;

import com.alongtheway.domain.narrative.Journal;
import com.alongtheway.domain.world.Item;
import com.alongtheway.domain.world.Location;

/**
 * Represents the player in the game.
 * Stores the player's basic information, current location,
 * inventory, and journal.
 */
public class Player {

    private String playerId;
    private String name;
    private Location location;
    private Inventory inventory;
    private Journal journal;

    /**
     * Creates a new player.
     *
     * @param playerId unique ID of the player
     * @param name     player's name
     * @param location player's starting location
     * @param journal  player's journal
     */
    public Player(String playerId, String name, Location location, Journal journal) {
        this.playerId = playerId;
        this.name = name;
        this.location = location;
        this.inventory = new Inventory();
        this.journal = journal;
    }
    public String getPlayerId() {
        return playerId;
    }
    public String getName() {
        return name;
    }
    public Location getLocation() {
        return location;
    }
    public void setLocation(Location location) {
        this.location = location;
    }
    public Inventory getInventory() {
        return inventory;
    }
    public Journal getJournal() {
        return journal;
    }
    public boolean takeItem(Item item) {
        return inventory.addItem(item);
    }
    public Item dropItem(String itemId) {
        return inventory.removeItem(itemId);
    }
}