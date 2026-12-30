package com.alongtheway.repository;

import java.io.IOException;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.assessment.AssessmentDimension;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Loads assessment observations from a JSON file.
 *
 * <p>Reads the JSON with the external library Jackson.
 */
public class ObservationRepository {

    /**
     * Root node containing the observation data loaded from JSON.
     */
    private final JsonNode root;

    /**
     * Reads the observation file.
     *
     * @throws IOException if the file is missing or is not valid JSON
     */
    public ObservationRepository() throws IOException {
        this(GameConstants.Resources.OBSERVATIONS);
    }

    /**
     * Reads a file from a path.
     *
     * @param resource the path of the JSON file
     * @throws IOException if the file is missing or is not valid JSON
     */
    public ObservationRepository(String resource) throws IOException {
        this.root = JsonUtils.read(resource);
    }

    /**
     * Builds the observations.
     *
     * @return the observations by the key `location/action/target`
     */
    public Map<String, Map<AssessmentDimension, Integer>> load() {
        Map<String, Map<AssessmentDimension, Integer>> observations = new HashMap<>();

        for (Map.Entry<String, JsonNode> entry : this.root.properties()) {
            String observationKey = entry.getKey();
            Map<AssessmentDimension, Integer> dimensions = readDimensions(entry.getValue());

            observations.put(observationKey, dimensions);
        }

        return observations;
    }

    /**
     * Reads value of each dimension in an observation.
     *
     * @param node the JSON object of the observation
     * @return the value of each dimension
     */
    private Map<AssessmentDimension, Integer> readDimensions(JsonNode node) {
        Map<AssessmentDimension, Integer> dimensions = new EnumMap<>(AssessmentDimension.class);

        for (Map.Entry<String, JsonNode> entry : node.properties()) {
            AssessmentDimension dimension = AssessmentDimension.valueOf(entry.getKey());
            dimensions.put(dimension, entry.getValue().asInt());
        }

        return dimensions;
    }
}
