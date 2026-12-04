package com.alongtheway.domain.assessment;

import java.util.List;

/**
 * Stores an action observed during the game and its assessment dimensions.
 */
public class ObservationRecord {

    private final String locationId;
    private final String action;
    private final String targetId;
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

    public String getLocationId() {
        return this.locationId;
    }
    public String getAction() {
        return this.action;
    }
    public String getTargetId() {
        return this.targetId;
    }
    public List<Dimension> getDimensions() {
        return this.dimensions;
    }
}