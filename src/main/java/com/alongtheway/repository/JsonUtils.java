package com.alongtheway.repository;

import com.alongtheway.config.GameConstants;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Provides helper methods for reading JSON files and their values.
 *
 * <p>JSON is parsed with the external library Jackson (jackson-databind,
 * https://github.com/FasterXML/jackson), which is not our own work. Only the
 * {@code repository} package uses it.
 */
final class JsonUtils {

    /**
     * Jackson object that parses JSON text (external library).
     */
    private static final ObjectMapper MAPPER = new ObjectMapper();

    /**
     * Prevents creating instances of this utility class.
     */
    private JsonUtils() {
    }

    /**
     * Reads a JSON file from the classpath.
     *
     * @param resource the path of the file
     * @return the content of the file
     * @throws IOException if the file does not exist or is not valid JSON
     */
    static JsonNode read(String resource) throws IOException {
        InputStream stream = JsonUtils.class.getResourceAsStream(resource);
        if (stream == null) {
            throw new IOException(
                String.format(GameConstants.Messages.ERROR_RESOURCE_NOT_FOUND, resource)
            );
        }
        return MAPPER.readTree(stream);
    }

    /**
     * Reads a text field.
     *
     * @param node  the JSON object
     * @param field the name of the field
     * @return the text value or an empty string
     */
    static String text(JsonNode node, String field) {
        return node.path(field).asText();
    }

    /**
     * Reads a boolean field.
     *
     * @param node  the JSON object
     * @param field the name of the field
     * @return the boolean value, or false by default
     */
    static boolean bool(JsonNode node, String field) {
        return node.path(field).asBoolean();
    }

    /**
     * Reads a JSON array of strings.
     *
     * @param array the JSON array
     * @return the string elements or an empty list
     */
    static List<String> texts(JsonNode array) {
        List<String> result = new ArrayList<>();
        for (JsonNode element : array) {
            result.add(element.asText());
        }
        return result;
    }

    /**
     * Reads a JSON object whose values are strings.
     *
     * @param object the JSON object
     * @return the entries of the file
     */
    static Map<String, String> textMap(JsonNode object) {
        Map<String, String> result = new LinkedHashMap<>();

        for (Map.Entry<String, JsonNode> field : object.properties()) {
            result.put(
                field.getKey(),
                field.getValue().asText()
            );
        }
        return result;
    }
}