public class Constructors {
    static class Student {
        String name;
        int age;
        double marks;

        Student() {
            name = "Unknown";
            age = 0;
            marks = 0.0;
        }

        Student(String name) {
            this.name = name;
        }

        Student(String name, int age, double marks) {
            this.name = name;
            this.age = age;
            this.marks = marks;
        }

        Student(Student other) {
            this.name = other.name;
            this.age = other.age;
            this.marks = other.marks;
        }

        void show() {
            System.out.println(name + " " + age + " " + marks);
        }
    }

    static class Box {
        int length, width, height;

        Box() {
            this(1, 1, 1);
        }

        Box(int side) {
            this(side, side, side);
        }

        Box(int l, int w, int h) {
            length = l;
            width = w;
            height = h;
        }

        int volume() {
            return length * width * height;
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Asha");
        Student s3 = new Student("Ravi", 20, 88.5);
        Student s4 = new Student(s3);
        s1.show();
        s2.show();
        s3.show();
        s4.show();

        System.out.println(new Box().volume());
        System.out.println(new Box(3).volume());
        System.out.println(new Box(2, 3, 4).volume());
    }
}
