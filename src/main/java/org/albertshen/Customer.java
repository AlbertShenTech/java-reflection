package org.albertshen;

/**
 * Simple POJO representing a customer.
 * Includes @Printable annotation for methods that should be invoked via reflection.
 */
public class Customer {
    private String name;
    private String email;

    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }

    @Printable
    public void printName() {
        System.out.println("Customer name: " + name);
    }

    @Printable
    public void printEmail() {
        System.out.println("Customer email: " + email);
    }
}
