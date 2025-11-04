package org.albertshen;

/**
 * Represents an order object that depends on Customer and Address.
 *
 * The @Autowired constructor demonstrates constructor injection.
 */
public class Order {
    private Customer customer;
    private Address address;

    @Autowired
    public Order(Customer customer, Address address) {
        this.customer = customer;
        this.address = address;
    }

    public Order() {}

    public Customer getCustomer() { return customer; }
    public Address getAddress() { return address; }
}
