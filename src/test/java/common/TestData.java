package common;

import com.fasterxml.jackson.databind.JsonNode;
import utils.JsonDataLoader;

import java.util.ArrayList;
import java.util.List;

public final class TestData {

    private static final String USERS_FILE = "testdata/users.json";
    private static final String CUSTOMERS_FILE = "testdata/customers.json";
    private static final String MESSAGES_FILE = "testdata/messages.json";

    private TestData() {
    }

    public static Credentials user(String key) {
        JsonNode users = JsonDataLoader.load(USERS_FILE).path("users");
        JsonNode user = users.path(key);
        if (user.isMissingNode()) {
            throw new IllegalArgumentException(
                    "No test user defined with key '" + key + "' in " + USERS_FILE + ". Available keys: " + keys(users));
        }
        return new Credentials(user.path("username").asText(), user.path("password").asText());
    }

    public static Customer customer(String key) {
        JsonNode customers = JsonDataLoader.load(CUSTOMERS_FILE).path("customers");
        JsonNode customer = customers.path(key);
        if (customer.isMissingNode()) {
            throw new IllegalArgumentException(
                    "No customer defined with key '" + key + "' in " + CUSTOMERS_FILE + ". Available keys: " + keys(customers));
        }
        return new Customer(
                customer.path("firstName").asText(),
                customer.path("lastName").asText(),
                customer.path("postalCode").asText());
    }

    public static String message(String key) {
        JsonNode messages = JsonDataLoader.load(MESSAGES_FILE).path("messages");
        JsonNode message = messages.path(key);
        if (message.isMissingNode()) {
            throw new IllegalArgumentException(
                    "No message defined with key '" + key + "' in " + MESSAGES_FILE + ". Available keys: " + keys(messages));
        }
        return message.asText();
    }

    private static List<String> keys(JsonNode node) {
        List<String> names = new ArrayList<>();
        node.fieldNames().forEachRemaining(names::add);
        return names;
    }
}
