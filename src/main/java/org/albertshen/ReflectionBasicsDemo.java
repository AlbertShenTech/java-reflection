package org.albertshen;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ReflectionBasicsDemo {
    public static void main(String[] args) throws Exception {
        // -----------------------------
        // 1. Normal access without reflection
        // -----------------------------
        accessMembersNormally();

        // -----------------------------
        // 2. Obtaining Class objects
        // -----------------------------
        getClassObjects();

        // -----------------------------
        // 3. Field introspection
        // -----------------------------
        getDeclaredFields();
        getPublicFields();
        getSuperclassFields();
        getSpecificField();
        nonExistentField();

        // -----------------------------
        // 4. Static fields and methods via reflection
        // -----------------------------
        staticField();
        staticMethod();

        // -----------------------------
        // 5. Creating instances dynamically
        // -----------------------------
        createInstanceNoArg();
        createInstanceWithParams();

        // -----------------------------
        // 6. Runtime type checking and type-safe casting
        // -----------------------------
        runtimeTypeCheck();
        typeSafeCast();

        // -----------------------------
        // 7. Instance field and method access via reflection
        // -----------------------------
        accessInstanceField();
        invokeInstanceMethod();
        instanceFieldAndMethodAccess();
    }

    private static void accessMembersNormally() {
        // 1. Access static field
        int publicStaticField = User.publicStaticField;
        System.out.println("Static field: " + publicStaticField);

        // 2. Call static method
        User.myPublicStaticMethod();

        // 3. Instantiate User object
        User user = new User("Albert", 20);

        // 4. Access instance field
        String name = user.name;
        System.out.println("Instance field: " + name);

        // 5. Call instance method
        user.myPublicMethod();
    }

    private static void getClassObjects() throws ClassNotFoundException {
        // 1. Using class literal to get the Class object
        // - The most direct way, class is determined at compile time (static reference)
        // - Does NOT trigger class initialization; initialization occurs when accessing static members or creating an instance
        Class<User> clazz1 = User.class;
        System.out.println("Class literal: " + clazz1);

        // 2. Getting Class object from an instance using getClass()
        // - Returns the runtime class of the object
        // - Use wildcard ? as the type parameter because the exact type can only be determined at runtime
        User user = new User("Albert", 20);
        Class<?> clazz2 = user.getClass();
        System.out.println("From instance: " + clazz2);

        // 3. Using Class.forName() to get the Class object
        // - Dynamically loads the class at runtime, pass the fully qualified class name (package + class)
        // - Triggers class initialization, executes static blocks
        Class<?> clazz3 = Class.forName("org.albertshen.User");
        System.out.println("From Class.forName: " + clazz3);
    }

    /**
     * 1. Get all declared fields of the class (regardless of access modifier)
     * - Does NOT include fields from superclasses
     */
    private static void getDeclaredFields() throws ClassNotFoundException {
        Class<?> clazz = Class.forName("org.albertshen.User");
        Field[] fields = clazz.getDeclaredFields();
        System.out.println("Declared fields in " + clazz.getSimpleName() + ":");
        for (Field field : fields) {
            System.out.println(" - " + field.getName());
        }
    }

    /**
     * 2. Get all public fields of the class, including inherited public fields
     */
    private static void getPublicFields() throws ClassNotFoundException {
        Class<?> clazz = Class.forName("org.albertshen.User");
        Field[] fields = clazz.getFields();
        System.out.println("Public fields in " + clazz.getSimpleName() + " (including inherited):");
        for (Field field : fields) {
            System.out.println(" - " + field.getName());
        }
    }

    /**
     * 3. Get declared fields of the superclass
     */
    private static void getSuperclassFields() throws ClassNotFoundException {
        Class<?> clazz = Class.forName("org.albertshen.User");
        Field[] fields = clazz.getSuperclass().getDeclaredFields();
        System.out.println("Declared fields in superclass " + clazz.getSuperclass().getSimpleName() + ":");
        for (Field field : fields) {
            System.out.println(" - " + field.getName());
        }
    }

    /**
     * 4. Get a specific declared field by name
     * - Also demonstrates accessing annotations and type information
     */
    private static void getSpecificField() throws ClassNotFoundException, NoSuchFieldException {
        Class<?> clazz = Class.forName("org.albertshen.User");
        Field field = clazz.getDeclaredField("comments");
        System.out.println("Field name: " + field.getName());
        System.out.println("Field type: " + field.getType());
        System.out.println("Generic type: " + field.getGenericType());
        System.out.println("Annotation (MyAnnotation): " + field.getDeclaredAnnotation(MyAnnotation.class));
    }

    /**
     * 5. Demonstrate exception when field does not exist
     */
    private static void nonExistentField() throws ClassNotFoundException {
        Class<?> clazz = Class.forName("org.albertshen.User");
        String fieldName = "comments2";
        try {
            Field field = clazz.getDeclaredField(fieldName);
        } catch (NoSuchFieldException e) {
            System.out.println("Field '" + fieldName + "' does not exist in " + clazz.getSimpleName());
        }
    }

    /**
     * Demonstrates accessing and modifying static fields using Reflection.
     */
    private static void staticField() throws NoSuchFieldException, IllegalAccessException, ClassNotFoundException {
        Class<?> clazz = Class.forName("org.albertshen.User");

        // Access a public static field
        Field publicField = clazz.getDeclaredField("publicStaticField");
        System.out.println("Public static field value: " + publicField.get(null));

        // Access a private static field
        Field privateField = clazz.getDeclaredField("privateStaticField");
        // Bypass access check
        privateField.setAccessible(true);
        // Modify the private static field
        privateField.set(null, 100);
        System.out.println("Private static field updated value: " + privateField.get(null));
    }

    /**
     * Demonstrates listing and invoking static methods using Reflection.
     */
    private static void staticMethod() throws Exception {
        Class<?> clazz = Class.forName("org.albertshen.User");

        // List all declared methods
        Method[] methods = clazz.getDeclaredMethods();
        for (Method method : methods) {
            System.out.println("Declared method: " + method.getName());
        }

        // Invoke a public static method
        Method publicStaticMethod = clazz.getDeclaredMethod("myPublicStaticMethod");
        publicStaticMethod.invoke(null);

        // Invoke a private static method
        Method privateStaticMethod = clazz.getDeclaredMethod("myPrivateStaticMethod");
        privateStaticMethod.setAccessible(true);
        privateStaticMethod.invoke(null);

        // Invoke a private static method with parameters
        Method privateWithParam = clazz.getDeclaredMethod("myPrivateStaticMethod", String.class);
        privateWithParam.setAccessible(true);
        privateWithParam.invoke(null, "Hi there!");
    }

    /**
     * Demonstrates creating an instance using the no-argument constructor.
     */
    private static void createInstanceNoArg() throws Exception {
        Class<?> clazz = Class.forName("org.albertshen.User");
        Constructor<?> constructor = clazz.getDeclaredConstructor();
        Object obj = constructor.newInstance();
        System.out.println("User instance created with no-arg constructor: " + obj);
    }

    /**
     * Demonstrates creating an instance using a parameterized constructor.
     */
    private static void createInstanceWithParams() throws Exception {
        Class<?> clazz = Class.forName("org.albertshen.User");
        Constructor<?> constructor = clazz.getDeclaredConstructor(String.class, int.class);
        Object obj = constructor.newInstance("Albert", 20);
        System.out.println("User instance created with parameters: " + obj);
    }

    /**
     * 1. Runtime type check using instanceof
     * - Suitable when the exact type is unknown at compile time
     * - Allows safe casting after checking type
     */
    private static void runtimeTypeCheck() throws Exception {
        Class<?> clazz = Class.forName("org.albertshen.User");
        Constructor<?> constructor = clazz.getDeclaredConstructor(String.class, int.class);
        Object obj = constructor.newInstance("Albert", 20);

        // Runtime type check
        if (obj instanceof User) {
            User user = (User) obj; // safe cast after instanceof check
            System.out.println("Runtime check: User instance created with name = "
                    + user.getName() + ", age = " + user.getAge());
        }
    }

    /**
     * Demonstrates type-safe casting of a dynamically created instance.
     *
     * Key point:
     * - Class.cast provides a type-safe cast at runtime.
     * - Only works when the Class object has a concrete, known generic type
     *   (e.g., Class<User>) because the compiler can enforce type safety.
     * - Does NOT work for Class<?> obtained dynamically at runtime without a specific type.
     */
    private static void typeSafeCast() throws Exception {
        Class<User> clazz = User.class; // concrete generic type
        Constructor<?> paramConstructor = clazz.getDeclaredConstructor(String.class, int.class);
        Object obj = paramConstructor.newInstance("Albert", 20);

        User user = clazz.cast(obj); // type-safe cast
        System.out.println("User instance cast using Class.cast: " + user.getName());
    }

    /**
     * Access a specific instance field dynamically
     * - Shows how to bypass access checks for private fields
     */
    private static void accessInstanceField() throws Exception {
        Class<?> clazz = Class.forName("org.albertshen.User");
        Constructor<?> constructor = clazz.getDeclaredConstructor(String.class, int.class);
        Object obj = constructor.newInstance("Albert", 20);

        // Access instance field
        Field nameField = clazz.getDeclaredField("name");
        nameField.setAccessible(true); // allow access if private
        Object value = nameField.get(obj); // get field value
        System.out.println("Accessed name field value: " + value);
    }

    /**
     * Invoke a specific instance method dynamically
     * - Shows how to call a method via Reflection
     */
    private static void invokeInstanceMethod() throws Exception {
        Class<?> clazz = Class.forName("org.albertshen.User");
        Constructor<?> constructor = clazz.getDeclaredConstructor(String.class, int.class);
        Object obj = constructor.newInstance("Albert", 20);

        // Invoke instance method
        Method printMethod = clazz.getDeclaredMethod("myPublicMethod");
        printMethod.invoke(obj); // invoke on the instance
    }

    /**
     * Demonstrates accessing and modifying instance fields and invoking instance methods using Reflection.
     *
     * Key points:
     * - Similar to operating on static fields/methods
     * - Difference: pass the object instance instead of null
     * - Can access private and even final fields (breaks encapsulation)
     * - Invokes both public and private methods with or without parameters
     */
    private static void instanceFieldAndMethodAccess() throws Exception {
        Class<?> clazz = Class.forName("org.albertshen.User");

        // 1. Create an instance using parameterized constructor
        Constructor<?> constructor = clazz.getConstructor(String.class, int.class);
        Object obj = constructor.newInstance("Albert", 20);

        // 2. Access and modify a public instance field
        Field nameField = clazz.getDeclaredField("name");
        nameField.set(obj, "Anderson"); // set value for this instance
        System.out.println("Updated name field: " + nameField.get(obj));

        // 3. Access and modify a private final field
        Field ageField = clazz.getDeclaredField("age");
        ageField.setAccessible(true); // allow access to private field
        ageField.set(obj, 30);        // modify value
        System.out.println("Updated age field (private final): " + ageField.get(obj));

        // ⚠️ Note: modifying private/final fields breaks encapsulation and design principles

        // 4. Invoke a public instance method
        Method publicMethod = clazz.getDeclaredMethod("myPublicMethod");
        publicMethod.invoke(obj);

        // 5. Invoke a private instance method with parameters
        Method privateMethod = clazz.getDeclaredMethod("myPrivateMethod", String.class, String.class);
        privateMethod.setAccessible(true); // allow access to private method
        privateMethod.invoke(obj, "Hi there", "!");
    }
}


