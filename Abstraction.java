public class Abstraction {
    static abstract class Employee {
        protected String name;
        protected double baseSalary;

        Employee(String name, double baseSalary) {
            this.name = name;
            this.baseSalary = baseSalary;
        }

        abstract double calculateSalary();

        void display() {
            System.out.println(name + " earns " + calculateSalary());
        }
    }

    static class FullTime extends Employee {
        FullTime(String name, double baseSalary) {
            super(name, baseSalary);
        }

        @Override
        double calculateSalary() {
            return baseSalary + baseSalary * 0.2;
        }
    }

    static class PartTime extends Employee {
        int hours;
        double rate;

        PartTime(String name, int hours, double rate) {
            super(name, 0);
            this.hours = hours;
            this.rate = rate;
        }

        @Override
        double calculateSalary() {
            return hours * rate;
        }
    }

    static class Manager extends FullTime {
        double bonus;

        Manager(String name, double baseSalary, double bonus) {
            super(name, baseSalary);
            this.bonus = bonus;
        }

        @Override
        double calculateSalary() {
            return super.calculateSalary() + bonus;
        }
    }

    static abstract class Game {
        abstract void initialize();

        abstract void play();

        abstract void end();

        final void run() {
            initialize();
            play();
            end();
        }
    }

    static class Chess extends Game {
        void initialize() {
            System.out.println("Chess board ready");
        }

        void play() {
            System.out.println("Playing chess");
        }

        void end() {
            System.out.println("Chess finished");
        }
    }

    public static void main(String[] args) {
        Employee[] list = {
            new FullTime("Anil", 50000),
            new PartTime("Sara", 80, 300),
            new Manager("Rita", 70000, 15000)
        };
        for (Employee e : list) e.display();

        new Chess().run();
    }
}
