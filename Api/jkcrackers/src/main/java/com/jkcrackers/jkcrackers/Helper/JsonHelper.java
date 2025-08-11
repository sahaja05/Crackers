package com.jkcrackers.jkcrackers.Helper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * class for JSON parsing and serialization of objects using Jackson.
 * This class provides static helper methods to parse JSON strings into objects
 * and serialize objects into JSON strings.
 */
public class JsonHelper {

    /**
     * Parses a JSON string into an object of the specified type.
     * This method uses Jackson's {@link ObjectMapper} to convert a JSON-formatted
     * string into an instance of the provided class type.
     *
     * @param jsonString The JSON string to parse.
     * @param className The class type to convert the JSON string into.
     * @return An instance of the specified class type parsed from the JSON string.
     * @param <T> The type of the object to be returned.
     * @throws RuntimeException If the JSON string cannot be processed or converted to the specified class type.
     */
    public static <T> T parse(String jsonString, Class<T> className) {
        try {
            ObjectMapper objectMapper = new ObjectMapper(); //
            return objectMapper.readValue(jsonString, className);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    /**
     * Serializes an object into its JSON string representation.
     * This method uses Jackson's {@link ObjectMapper} to convert an object into a
     * JSON-formatted string.
     *
     * @param object The object to be serialized.
     * @return A JSON string representing the object.
     * @param <T>  The type of the object to be serialized.
     * @throws RuntimeException If the object cannot be serialized to JSON.
     */
    public static <T> String serialize(T object) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
