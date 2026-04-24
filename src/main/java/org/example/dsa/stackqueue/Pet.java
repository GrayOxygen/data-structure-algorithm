package org.example.dsa.stackqueue;

public class Pet {
    private String type;
    private int id;

    public Pet(String type, int id) {
        this.type = type;
        this.id = id;
    }

    public Pet(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}

class Dog extends Pet {
    public Dog(String type) {
        super("dog ");
    }
}

class Cat extends Pet {
    public Cat(String type) {
        super("cat");
    }
}