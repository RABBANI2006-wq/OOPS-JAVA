public class ClassesAndObjects {
    static class Car {
        String brand;
        String color;
        int speed;

        void accelerate(int amount) {
            speed += amount;
        }

        void brake(int amount) {
            speed = Math.max(0, speed - amount);
        }

        void display() {
            System.out.println(brand + " " + color + " running at " + speed + " km/h");
        }
    }

    static class Counter {
        static int count = 0;
        int id;

        Counter() {
            id = ++count;
        }
    }

    public static void main(String[] args) {
        Car c1 = new Car();
        c1.brand = "Toyota";
        c1.color = "Red";
        c1.accelerate(60);
        c1.display();

        Car c2 = new Car();
        c2.brand = "Honda";
        c2.color = "Blue";
        c2.accelerate(80);
        c2.brake(30);
        c2.display();

        Car c3 = c1;
        c3.accelerate(20);
        c1.display();

        new Counter();
        new Counter();
        Counter last = new Counter();
        System.out.println(Counter.count + " " + last.id);
    }
}
