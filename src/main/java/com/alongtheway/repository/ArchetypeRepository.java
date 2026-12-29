package com.alongtheway.repository;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.assessment.AssessmentDimension;
import com.alongtheway.domain.assessment.Archetype;
import static com.alongtheway.repository.JsonUtils.text;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Loads player archetypes and their assessment weights from a JSON file.
 *
 * <p>Reads the JSON with the external library Jackson.
 */
public class ArchetypeRepository {
    private static final String NAME = "name";
    private static final String DESCRIPTION = "description";
    private static final String WEIGHTS = "weights";
    /**
     * Root node containing the archetype data loaded from the JSON file.
     */
    private final JsonNode root;

    /**
     * Reads the archetype file.
     *
     * @throws IOException if the file is missing or is not valid JSON
     */
    public ArchetypeRepository() throws IOException {
        this(GameConstants.Resources.ARCHETYPES);
    }

    /**
     * Reads a file from a path.
     *
     * @param resource the path of the JSON file
     * @throws IOException if the file is missing or is not valid JSON
     */
    public ArchetypeRepository(String resource) throws IOException {
        this.root = JsonUtils.read(resource);
    }

    /**
     * Builds the archetypes.
     *
     * @return the archetypes in file order
     */
    public List<Archetype> load() {
        List<Archetype> archetypes = new ArrayList<>();
        for (JsonNode node : root) {
            archetypes.add(
                new Archetype(
                    text(node, NAME),
                    text(node, DESCRIPTION),
                    readWeights(node.path(WEIGHTS))
                )
            );
        }
        return archetypes;
    }

    /**
     * Reads how much each dimension counts for an archetype.
     *
     * @param node the {@code weights} object of the archetype
     * @return the weights in the order of the file
     */
    private Map<AssessmentDimension, Double> readWeights(JsonNode node) {
        Map<AssessmentDimension, Double> weights = new LinkedHashMap<>();

        for (Map.Entry<String, JsonNode> field : node.properties()) {
            String key = field.getKey();
            Double value = field.getValue().asDouble();

            weights.put(AssessmentDimension.valueOf(key), value);
        }
        return weights;
    }
}