public class OverloadingAndOverriding {
    static class Printer {
        void print(int x) {
            System.out.println("int: " + x);
        }

        void print(double x) {
            System.out.println("double: " + x);
        }

        void print(String x) {
            System.out.println("String: " + x);
        }

        void print(String x, int times) {
            for (int i = 0; i < times; i++) System.out.println(x);
        }

        void print(int x, String y) {
            System.out.println(x + " " + y);
        }
    }

    static class Bank {
        double rateOfInterest() {
            return 0;
        }

        String describe() {
            return "Generic bank";
        }
    }

    static class SBI extends Bank {
        @Override
        double rateOfInterest() {
            return 6.5;
        }

        @Override
        String describe() {
            return "SBI bank";
        }
    }

    static class HDFC extends Bank {
        @Override
        double rateOfInterest() {
            return 7.1;
        }

        @Override
        String describe() {
            return "HDFC bank";
        }
    }

    static class Parent {
        void show() {
            System.out.println("Parent show");
        }

        static void greet() {
            System.out.println("Parent static greet");
        }
    }

    static class Child extends Parent {
        @Override
        void show() {
            super.show();
            System.out.println("Child show");
        }

        static void greet() {
            System.out.println("Child static greet");
        }
    }

    public static void main(String[] args) {
        Printer p = new Printer();
        p.print(10);
        p.print(10.5);
        p.print("hello");
        p.print("hi", 2);
        p.print(5, "apples");

        Bank[] banks = {new Bank(), new SBI(), new HDFC()};
        for (Bank b : banks) System.out.println(b.describe() + " " + b.rateOfInterest());

        Parent obj = new Child();
        obj.show();
        Parent.greet();
        Child.greet();
    }
}
