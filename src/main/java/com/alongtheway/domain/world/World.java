package com.alongtheway.domain.world;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Represents the game world and manages its locations.
 */
public class World {

    /**
     * All locations in the world, stored using their unique IDs.
     */
    private final Map<String, Location> locations = new LinkedHashMap<>();

    /**
     * Location where a new game session begins.
     */
    private Location startingLocation;

    /**
     * Adds a location unless it is null or its ID is already present.
     *
     * @param location the location to add
     */
    public void addLocation(Location location) {
        if (location != null) {
            locations.putIfAbsent(location.getLocationId(), location);
        }
    }

    /**
     * Returns a copy of this world's locations by ID.
     *
     * @return an unmodifiable map of locations
     */
    public Map<String, Location> getLocations() {
        return Map.copyOf(locations);
    }

    /**
     * Finds a location by its ID.
     *
     * @param locationId the location ID
     * @return the location, or null if its ID is not present
     */
    public Location getLocationById(String locationId) {
        return locations.get(locationId);
    }

    /**
     * Returns the starting location.
     *
     * @return the starting location
     */
    public Location getStartingLocation() {
        return startingLocation;
    }

    /**
     * Assigns the starting location for this world.
     *
     * @param startingLocation the location where a session should begin
     */
    public void setStartingLocation(Location startingLocation) {
        this.startingLocation = startingLocation;
    }

    /**
     * Finds the first location whose name or alias matches the query.
     *
     * @param query the location name or alias to search for
     * @return the matching location, or null if none matches
     */
    public Location findLocation(String query) {
        return locations.values()
                        .stream()
                        .filter(location -> location.matches(query))
                        .findFirst()
                        .orElse(null);
    }
}