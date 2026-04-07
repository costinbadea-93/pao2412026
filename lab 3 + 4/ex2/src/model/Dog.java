package model;

import java.io.Serializable;

public class Dog implements Serializable {

    private static final long serialVersionUID = 1L; // pentru a asigura compatibilitatea între versiuni

    private String name;
    private transient int age;

    public Dog(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
