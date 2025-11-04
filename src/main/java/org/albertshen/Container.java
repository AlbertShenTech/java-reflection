package org.albertshen;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/**
 * A simple Dependency Injection (DI) container implemented using Java Reflection.
 *
 * Responsibilities:
 * ✅ Scan @Bean methods in Config
 * ✅ Cache bean factory methods
 * ✅ Create and store singleton service objects
 * ✅ Support constructor-based dependency injection using @Autowired
 *
 * This mimics a very small part of what Spring IoC does internally.
 */
public class Container {
    private Map<Class<?>, Method> methods;     // Maps return type -> @Bean method
    private Object config;                     // Instance of Config
    private Map<Class<?>, Object> services;    // Singleton service instances

    /**
     * Initializes the container:
     * 1. Load Config class via reflection
     * 2. Find all @Bean methods
     * 3. Store them in methods map
     * 4. Create a Config instance
     */
    public void init() throws ClassNotFoundException, NoSuchMethodException,
            InvocationTargetException, InstantiationException, IllegalAccessException {

        this.methods = new HashMap<>();   // Prepare map to hold bean factory methods
        this.services = new HashMap<>();  // Prepare map to cache created services

        // Load Config class dynamically
        Class<?> clazz = Class.forName("org.albertshen.Config");
        Method[] methods = clazz.getDeclaredMethods();

        // Iterate through methods and store those annotated with @Bean
        for (Method method : methods) {
            if (method.isAnnotationPresent(Bean.class)) {
                // Map the return type to its factory method
                this.methods.put(method.getReturnType(), method);
            }
        }

        // Create an instance of Config to call factory methods later
        this.config = clazz.getConstructor().newInstance();
    }

    /**
     * Retrieves a service instance by its class type.
     *
     * Behavior:
     * ✅ Return cached service if exists
     * ✅ Otherwise call the @Bean factory method to create one
     * ✅ Cache created instance (singleton behavior)
     */
    public Object getServiceInstanceByClass(Class<?> clazz)
            throws InvocationTargetException, IllegalAccessException {

        // Return cached instance if it already exists
        if (this.services.containsKey(clazz)) {
            return this.services.get(clazz);
        }

        // If there's a factory method for this class, invoke it
        if (this.methods.containsKey(clazz)) {
            Method factoryMethod = this.methods.get(clazz);

            // Call the method on the Config instance to create the object
            Object obj = factoryMethod.invoke(this.config);

            // Cache the created object for singleton behavior
            this.services.put(clazz, obj);

            return obj;
        }

        // No factory method found, return null
        return null;
    }

    /**
     * Creates an instance of the given class.
     *
     * Behavior:
     * ✅ If a constructor is annotated with @Autowired, resolve its dependencies
     *    from the container and inject them
     * ✅ Otherwise use default constructor
     */
    public Object createInstance(Class<?> clazz)
            throws InvocationTargetException, IllegalAccessException,
            InstantiationException, NoSuchMethodException {

        // Get all constructors of the class
        Constructor<?>[] constructors = clazz.getDeclaredConstructors();

        // Check for @Autowired constructor
        for (Constructor<?> constructor : constructors) {
            if (constructor.isAnnotationPresent(Autowired.class)) {

                // Resolve all constructor parameter types
                Class<?>[] parameterTypes = constructor.getParameterTypes();
                Object[] arguments = new Object[parameterTypes.length];

                // Fetch each dependency from the container
                for (int i = 0; i < parameterTypes.length; i++) {
                    arguments[i] = getServiceInstanceByClass(parameterTypes[i]);
                }

                // Create instance using the constructor with injected arguments
                return constructor.newInstance(arguments);
            }
        }

        // No @Autowired constructor found, use default constructor
        return clazz.getConstructor().newInstance();
    }
}
