package com.alongtheway.domain.assessment;

import java.util.List;

/**
 * Stores an action observed during the game and its assessment dimensions.
 */
public class ObservationRecord {

    /**
     * ID of the location where the action was performed.
     */
    private final String locationId;

    /**
     * Action performed by the player.
     */
    private final String action;

    /**
     * ID of the character or item involved in the action.
     */
    private final String targetId;

    /**
     * Assessment dimensions recorded for the action.
     */
    private final List<Dimension> dimensions;

    /**
     * Records the observation of an action in a location.
     *
     * @param locationId the location where the action was done
     * @param action     the player action
     * @param targetId   the ID of the target (a character or an item)
     * @param dimensions the dimension list of the observation
     */
    public ObservationRecord(
        String locationId,
        String action,
        String targetId,
        List<Dimension> dimensions
    ) {
        this.locationId = locationId;
        this.action = action;
        this.targetId = targetId;
        this.dimensions = List.copyOf(dimensions);
    }

    /**
     * Returns the ID of the location where the action was performed.
     *
     * @return the location ID
     */
    public String getLocationId() {
        return this.locationId;
    }

    /**
     * Returns the observed action.
     *
     * @return the action
     */
    public String getAction() {
        return this.action;
    }

    /**
     * Returns the ID of the action's target.
     *
     * @return the target ID
     */
    public String getTargetId() {
        return this.targetId;
    }

    /**
     * Returns the assessment dimensions recorded for the action.
     *
     * @return the list of dimensions
     */
    public List<Dimension> getDimensions() {
        return this.dimensions;
    }
}