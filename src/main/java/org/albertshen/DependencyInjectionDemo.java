package org.albertshen;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * DependencyInjectionDemo
 *
 * Demonstrates how Java Reflection can be used to simulate dependency injection.
 * This class has two main approaches:
 * 1. manualInjection() - manually creating and wiring objects without reflection
 * 2. reflectionInjection() - using reflection to dynamically create and inject dependencies
 *
 * Purpose:
 * - To help learners understand the real use-case of reflection in frameworks like Spring.
 * - Shows the difference between traditional object creation and reflective DI.
 */
public class DependencyInjectionDemo {

    public static void main(String[] args) throws Exception {
        // Entry point for running the demonstration.
        // You can choose to call manualInjection() or reflectionInjection() to see different approaches.

        // 1. Manual injection (classic approach)
        manualInjection();

        // 2. Reflection-based injection: dynamically create objects and inject dependencies using class names
        reflectionInjection("org.albertshen.Order", "customer");
        reflectionInjection("org.albertshen.User", "message");
    }

    /**
     * Demonstrates manual dependency injection without using reflection.
     *
     * Steps:
     * 1. Create instances of Address and Customer manually.
     * 2. Inject dependencies into Order by passing them to its constructor.
     * 3. Access and use the injected objects to show that dependencies are properly set.
     *
     * Purpose:
     * ✅ Show the traditional, explicit way to wire objects together.
     * ✅ Contrast with the reflection-based DI approach in reflectionInjection().
     */
    private static void manualInjection() {
        Address address = new Address("345 Spear Street", "94105"); // Create Address instance manually
        Customer customer = new Customer("Albert", "albert@gmail.com"); // Create Customer instance manually
        Order order = new Order(customer, address); // Inject dependencies via constructor

        // Use the injected objects
        order.getCustomer().printName();  // Print customer name
        order.getAddress().printStreet(); // Print address street
    }

    /**
     * Demonstrates reflection-based dependency injection and dynamic method invocation.
     *
     * Key points:
     * 1. The target class and its dependent fields can be specified as strings.
     *    - Example 1: "org.albertshen.Order" -> depends on Customer and Address
     *    - Example 2: "org.albertshen.User"  -> depends on Message
     * 2. Uses a simple Container to resolve dependencies automatically.
     * 3. Calls all methods annotated with @Printable on the injected objects.
     *
     * Purpose:
     * ✅ Show how reflection enables flexible DI without hardcoding types.
     * ✅ Illustrate dynamic method invocation and field access.
     */
    private static void reflectionInjection(String targetClassName, String fieldName) throws Exception {
        // 1. Load target class dynamically
        Class<?> clazz = Class.forName(targetClassName);

        // 2. Access the dependent field dynamically
        Field field = clazz.getDeclaredField(fieldName);

        // 3. Initialize the DI container
        Container container = new Container();
        container.init();

        // 4. Create an instance of the target class with dependencies injected
        Object obj = container.createInstance(clazz);

        // 5. Access the injected field
        field.setAccessible(true);
        Object fieldValue = field.get(obj);

        // 6. Invoke all methods annotated with @Printable
        Method[] methods = fieldValue.getClass().getDeclaredMethods();
        for (Method method : methods) {
            if (method.getDeclaredAnnotation(Printable.class) != null) {
                method.invoke(fieldValue);
            }
        }
    }
}
