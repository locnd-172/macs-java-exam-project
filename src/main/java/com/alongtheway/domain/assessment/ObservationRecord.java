package com.alongtheway.domain.assessment;

import java.util.List;

public class ObservationRecord {

    private final String locationId;
    private final String action;
    private final String targetId;
    private final List<ObservationDefinition> definitions;

    /**
     * Records the observation of an action in a location.
     *
     * @param locationId  the location where the action was done
     * @param action      the player action
     * @param targetId    the ID of the target (a character or an item)
     * @param definitions the definitions of the observation
     */
    public ObservationRecord(
        String locationId,
        String action,
        String targetId,
        List<ObservationDefinition> definitions
    ) {
        this.locationId = locationId;
        this.action = action;
        this.targetId = targetId;
        this.definitions = List.copyOf(definitions);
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

    public List<ObservationDefinition> getDefinitions() {
        return this.definitions;
    }
}
