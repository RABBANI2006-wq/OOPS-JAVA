package com.school.model;

public class Registry {
    public static void show(Person p) {
        System.out.println(p.name);
        System.out.println(p.age);
        System.out.println(p.id);
        System.out.println(p.packageInfo());
        System.out.println(p.protectedInfo());
        System.out.println(p.getSecret());
    }
}
