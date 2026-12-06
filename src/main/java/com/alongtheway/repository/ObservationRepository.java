package com.alongtheway.repository;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.alongtheway.config.GameConstants;
import com.alongtheway.config.enums.AssessmentDimension;
import com.alongtheway.domain.assessment.Dimension;
import static com.alongtheway.repository.JsonUtils.text;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Loads assessment observation definitions from the world JSON file.
 *
 * <p>Reads the JSON with the external library Jackson.
 */
public class ObservationRepository {

    private static final String LOCATIONS = "locations";
    private static final String ID = "id";
    private static final String OBSERVATIONS = "observations";
    private static final String DIMENSION = "dimension";
    private static final String VALUE = "value";
    /**
     * Root node containing the world data loaded from JSON.
     */
    private final JsonNode root;

    /**
     * Reads the world file which also contains the observations.
     *
     * @throws IOException if the file is missing or is not valid JSON
     */
    public ObservationRepository() throws IOException {
        this(GameConstants.Resources.WORLD);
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
     * Builds the observation definitions of the locations.
     *
     * @return the definitions by location, action and target
     */
    public Map<String, Map<String, Map<String, List<Dimension>>>> load() {
        Map<String, Map<String, Map<String, List<Dimension>>>> definitions = new LinkedHashMap<>();

        for (JsonNode locationNode : this.root.path(LOCATIONS)) {
            JsonNode actionsNode = locationNode.path(OBSERVATIONS);

            if (!actionsNode.isEmpty()) {
                String locationId = text(locationNode, ID);
                definitions.put(locationId, readActions(actionsNode));
            }
        }

        return definitions;
    }

    /**
     * Reads the definitions of a location, by action and target.
     *
     * @param actionsNode the observations object of a location
     * @return the definitions of each action, by target ID
     */
    private Map<String, Map<String, List<Dimension>>> readActions(JsonNode actionsNode) {
        Map<String, Map<String, List<Dimension>>> actions = new LinkedHashMap<>();

        for (Map.Entry<String, JsonNode> action : actionsNode.properties()) {
            Map<String, List<Dimension>> targets = new LinkedHashMap<>();

            for (Map.Entry<String, JsonNode> target : action.getValue().properties()) {
                List<Dimension> definitions = new ArrayList<>();

                for (JsonNode node : target.getValue()) {
                    definitions.add(new Dimension(
                        AssessmentDimension.valueOf(text(node, DIMENSION)),
                        node.path(VALUE).asInt()
                    ));
                }

                targets.put(target.getKey(), definitions);
            }

            actions.put(action.getKey(), targets);
        }

        return actions;
    }
}