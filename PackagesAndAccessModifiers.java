package com.school.app;

import com.school.model.Person;
import com.school.model.Registry;

public class PackagesAndAccessModifiers {
    static class Teacher extends Person {
        Teacher(String name, int age) {
            super(name, age, "T100", "teacher-secret");
        }

        void display() {
            System.out.println(name);
            System.out.println(age);
            System.out.println(protectedInfo());
            System.out.println(publicInfo());
        }
    }

    public static void main(String[] args) {
        Person p = new Person("Ravi", 30, "P001", "top-secret");
        System.out.println(p.name);
        System.out.println(p.publicInfo());
        System.out.println(p.getSecret());
        System.out.println(p.revealHidden());

        Teacher t = new Teacher("Anita", 40);
        t.display();

        Registry.show(p);
    }
}
