package com.alongtheway.config.constants;

/**
 * Contains the paths to the game's JSON resource files.
 */
public abstract class ResourceConstants {

    /**
     * Prevents creating instances of this class.
     */
    protected ResourceConstants() {
    }

    /**
     * Path to the world and its narrative content.
     */
    public static final String WORLD = "/narrative/world.json";

    /**
     * Path to the journal entries.
     */
    public static final String JOURNALS = "/narrative/journals.json";

    /**
     * Path to the player archetype definitions.
     */
    public static final String ARCHETYPES = "/narrative/archetypes.json";
}