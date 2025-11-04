package org.albertshen;

/**
 * Represents a physical address with street and postal code.
 * Can be used in reflective dependency injection demonstrations.
 */
public class Address {
    public String street;
    public String postCode;

    public Address(String street, String postCode) {
        this.street = street;
        this.postCode = postCode;
    }

    public String getStreet() {
        return street;
    }

    public String getPostCode() {
        return postCode;
    }

    @Printable
    public void printStreet() {
        System.out.println("Address street: " + street);
    }


    public void printPostCode() {
        System.out.println("Address postcode: " + postCode);
    }
}
