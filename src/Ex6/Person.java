package Ex6;

import static java.lang.System.out;

public class Person {
    String name;
    int age;

    public Person() {
    }

    public Person(String name) {
        this.name = name;
        out.println("Name: " + name);
    }

    public Person(int age) {
        this.age = age;
        out.println("Age: " + age);
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
        out.println("Name: " + name + " " + "Age: " + age);
    }
}
