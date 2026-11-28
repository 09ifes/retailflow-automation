package common;

public record Customer(String firstName, String lastName, String postalCode) {

    public Customer without(String field) {
        return switch (field) {
            case "first name" -> new Customer("", lastName, postalCode);
            case "last name" -> new Customer(firstName, "", postalCode);
            case "postal code" -> new Customer(firstName, lastName, "");
            default -> throw new IllegalArgumentException("Unknown checkout field: " + field);
        };
    }
}
