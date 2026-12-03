public class ThisAndSuper {
    static class Person {
        String name;
        int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        void introduce() {
            System.out.println("I am " + name + ", age " + age);
        }

        String role() {
            return "Person";
        }
    }

    static class Student extends Person {
        String course;
        String name = "Field in Student";

        Student(String name, int age, String course) {
            super(name, age);
            this.course = course;
        }

        Student(String name) {
            this(name, 18, "General");
        }

        @Override
        void introduce() {
            super.introduce();
            System.out.println("I study " + course);
        }

        @Override
        String role() {
            return "Student and also " + super.role();
        }

        void showNames() {
            System.out.println(this.name);
            System.out.println(super.name);
        }

        Student self() {
            return this;
        }

        Student setCourse(String course) {
            this.course = course;
            return this;
        }
    }

    public static void main(String[] args) {
        Student s = new Student("Neha", 21, "CS");
        s.introduce();
        System.out.println(s.role());
        s.showNames();

        Student t = new Student("Arjun");
        t.introduce();

        Student u = new Student("Zoya").setCourse("Maths").self();
        u.introduce();
    }
}
