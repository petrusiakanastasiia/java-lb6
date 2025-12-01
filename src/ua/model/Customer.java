package ua.model;

import ua.util.Utils;
import java.util.Comparator;

public record Customer(String id, String firstName, String lastName, String email)
        implements Comparable<Customer> {

    // Конструктор з валідацією
    public Customer {
        Utils.validateString(id, "ID");
        Utils.validateString(firstName, "Ім'я");
        Utils.validateString(lastName, "Прізвище");
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Некоректний email");
        }
    }

    public static Customer register(String firstName, String lastName, String email) {
        return new Customer(Utils.generateId(), firstName, lastName, email);
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public int compareTo(Customer other) {
        int result = this.lastName.compareToIgnoreCase(other.lastName);
        if (result == 0) {
            return this.firstName.compareToIgnoreCase(other.firstName);
        }
        return result;
    }

    public static final Comparator<Customer> BY_EMAIL = Comparator.comparing(Customer::email);
}