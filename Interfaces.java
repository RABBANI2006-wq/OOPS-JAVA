public class Interfaces {
    interface Drawable {
        void draw();
    }

    interface Resizable {
        void resize(int percent);
    }

    interface Printable {
        String PREFIX = "Item: ";

        void print();

        default void printTwice() {
            print();
            print();
        }

        static void info() {
            System.out.println("Printable interface");
        }
    }

    static class Image implements Drawable, Resizable, Printable {
        int size = 100;

        public void draw() {
            System.out.println("Drawing image of size " + size);
        }

        public void resize(int percent) {
            size = size * percent / 100;
        }

        public void print() {
            System.out.println(PREFIX + "Image " + size);
        }
    }

    interface Payment {
        void pay(double amount);
    }

    static class CreditCard implements Payment {
        public void pay(double amount) {
            System.out.println("Paid " + amount + " by credit card");
        }
    }

    static class UPI implements Payment {
        public void pay(double amount) {
            System.out.println("Paid " + amount + " by UPI");
        }
    }

    static class Cash implements Payment {
        public void pay(double amount) {
            System.out.println("Paid " + amount + " in cash");
        }
    }

    interface Animal {
        void sound();
    }

    interface Pet extends Animal {
        void play();
    }

    static class Dog implements Pet {
        public void sound() {
            System.out.println("Woof");
        }

        public void play() {
            System.out.println("Dog fetches the ball");
        }
    }

    public static void main(String[] args) {
        Image img = new Image();
        img.draw();
        img.resize(50);
        img.draw();
        img.printTwice();
        Printable.info();

        Payment[] methods = {new CreditCard(), new UPI(), new Cash()};
        for (Payment p : methods) p.pay(1200);

        Dog d = new Dog();
        d.sound();
        d.play();

        Runnable r = () -> System.out.println("Lambda implementing a functional interface");
        r.run();
    }
}
