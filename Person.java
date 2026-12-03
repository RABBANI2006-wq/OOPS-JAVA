package com.school.model;

public class Person {
    public String name;
    protected int age;
    String id;
    private String secret;

    public Person(String name, int age, String id, String secret) {
        this.name = name;
        this.age = age;
        this.id = id;
        this.secret = secret;
    }

    public String getSecret() {
        return secret;
    }

    private String hiddenInfo() {
        return "private method of Person";
    }

    public String revealHidden() {
        return hiddenInfo();
    }

    protected String protectedInfo() {
        return "protected method of Person";
    }

    String packageInfo() {
        return "default method of Person";
    }

    public String publicInfo() {
        return "public method of Person";
    }
}
