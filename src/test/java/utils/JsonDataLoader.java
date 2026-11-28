package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;

public final class JsonDataLoader {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonDataLoader() {
    }

    public static JsonNode load(String classpathResource) {
        try (InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream(classpathResource)) {
            if (in == null) {
                throw new IllegalArgumentException("Test data file not found on the classpath: " + classpathResource);
            }
            return MAPPER.readTree(in);
        } catch (IOException e) {
            throw new UncheckedIOException("Unable to read test data file: " + classpathResource, e);
        }
    }
}
