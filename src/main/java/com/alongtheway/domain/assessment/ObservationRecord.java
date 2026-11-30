package com.alongtheway.domain.assessment;

import java.util.List;

public class ObservationRecord {

    private final String locationId;
    private final String action;
    private final List<ObservationDefinition> definitions;

    /**
     * Records the observation of an action in a location.
     *
     * @param locationId  the location where the action was done
     * @param action      the player action
     * @param definitions the definitions of the observation
     */
    public ObservationRecord(String locationId, String action, List<ObservationDefinition> definitions) {
        this.locationId = locationId;
        this.action = action;
        this.definitions = List.copyOf(definitions);
    }

    public String getLocationId() {
        return this.locationId;
    }

    public String getAction() {
        return this.action;
    }

    public List<ObservationDefinition> getDefinitions() {
        return this.definitions;
    }
}
