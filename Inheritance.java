public class Inheritance {
    static class Animal {
        String name;

        Animal(String name) {
            this.name = name;
        }

        void eat() {
            System.out.println(name + " is eating");
        }

        void sleep() {
            System.out.println(name + " is sleeping");
        }
    }

    static class Dog extends Animal {
        Dog(String name) {
            super(name);
        }

        void bark() {
            System.out.println(name + " is barking");
        }
    }

    static class Puppy extends Dog {
        Puppy(String name) {
            super(name);
        }

        void weep() {
            System.out.println(name + " is weeping");
        }
    }

    static class Cat extends Animal {
        Cat(String name) {
            super(name);
        }

        void meow() {
            System.out.println(name + " is meowing");
        }
    }

    static class Vehicle {
        int wheels;

        Vehicle(int wheels) {
            this.wheels = wheels;
        }
    }

    static class Bike extends Vehicle {
        Bike() {
            super(2);
        }
    }

    static class Truck extends Vehicle {
        Truck() {
            super(6);
        }
    }

    public static void main(String[] args) {
        Dog d = new Dog("Tommy");
        d.eat();
        d.bark();
        d.sleep();

        Puppy p = new Puppy("Bruno");
        p.eat();
        p.bark();
        p.weep();

        Cat c = new Cat("Kitty");
        c.eat();
        c.meow();

        System.out.println(new Bike().wheels);
        System.out.println(new Truck().wheels);

        Animal a = new Dog("Rocky");
        a.eat();
        System.out.println(a instanceof Dog);
        System.out.println(a instanceof Cat);
    }
}
