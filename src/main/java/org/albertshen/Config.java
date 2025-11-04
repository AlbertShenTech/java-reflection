package org.albertshen;

/**
 * A configuration class that defines beans to be managed by the container.
 * Each method annotated with @Bean acts as a factory method that produces
 * an object for dependency injection.
 *
 * This imitates how Spring's @Configuration + @Bean works.
 */
public class Config {

    @Bean
    public Customer customer() {
        return new Customer("Albert", "albert@gmail.com");
    }

    @Bean
    public Address address() {
        return new Address("345 Spear Street", "94105");
    }

    @Bean
    public Message message() {
        return new Message("Hi there!");
    }
}
