package org.albertshen;

import java.util.List;

public class User extends Person {
    public String name;
    private final int age;
    private String email;
    private Message message;
    @MyAnnotation
    private List<String> comments;
    public static int publicStaticField = 1;
    private static int privateStaticField = 10;

    static {
        System.out.println("UserClass is initialized");
    }

    public User() {
        this.age = 20;
    }

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Autowired
    public User(Message message) {
        this.message = message;
        this.age = 18;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public void myPublicMethod() {
        System.out.println("This is a public method.");
    }

    private void myPrivateMethod() {
        System.out.println("This is a private method.");
    }

    private void myPrivateMethod(String content, String mark) {
        System.out.println("This is a private method with parameters. " + content + mark);
    }

    public static void myPublicStaticMethod() {
        System.out.println("This is a public static method.");
    }

    private static void myPrivateStaticMethod() {
        System.out.println("This is a private static method. ");
    }

    private static void myPrivateStaticMethod(String content) {
        System.out.println("This is a private static method with parameters. " + content);
    }
}
