package com.alongtheway.repository;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.alongtheway.config.GameConstants;
import com.alongtheway.config.enums.AssessmentDimension;
import com.alongtheway.domain.assessment.Dimension;
import com.alongtheway.domain.narrative.JournalEntry;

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
     * @return the definitions by the key `location/action/target`
     */
    public Map<String, List<Dimension>> load() {
        Map<String, List<Dimension>> definitions = new LinkedHashMap<>();

        for (JsonNode locationNode : this.root.path(LOCATIONS)) {
            String locationId = text(locationNode, ID);

            for (Map.Entry<String, JsonNode> action : locationNode.path(OBSERVATIONS).properties()) {
                for (Map.Entry<String, JsonNode> target : action.getValue().properties()) {
                    List<Dimension> dimensions = new ArrayList<>();

                    for (Map.Entry<String, JsonNode> dimension : target.getValue().properties()) {
                        dimensions.add(new Dimension(
                            AssessmentDimension.valueOf(dimension.getKey()),
                            dimension.getValue().asInt()
                        ));
                    }

                    definitions.put(
                        JournalEntry.key(locationId, action.getKey(), target.getKey()),
                        dimensions
                    );
                }
            }
        }

        return definitions;
    }
}
