package com.example.annotations_practical.java8Features.predicatesExp;

public class Friends {

    private String name;

    public Friends() {
    }

    public Friends(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Friends{" +
                "name='" + name + '\'' +
                '}';
    }
}
