public class Encapsulation {
    static class BankAccount {
        private String owner;
        private double balance;
        private final String accountNumber;

        BankAccount(String owner, String accountNumber, double initial) {
            this.owner = owner;
            this.accountNumber = accountNumber;
            this.balance = initial >= 0 ? initial : 0;
        }

        String getOwner() {
            return owner;
        }

        void setOwner(String owner) {
            if (owner != null && !owner.isBlank()) this.owner = owner;
        }

        String getAccountNumber() {
            return accountNumber;
        }

        double getBalance() {
            return balance;
        }

        boolean deposit(double amount) {
            if (amount <= 0) return false;
            balance += amount;
            return true;
        }

        boolean withdraw(double amount) {
            if (amount <= 0 || amount > balance) return false;
            balance -= amount;
            return true;
        }
    }

    static class Person {
        private String name;
        private int age;

        Person(String name, int age) {
            setName(name);
            setAge(age);
        }

        String getName() {
            return name;
        }

        void setName(String name) {
            this.name = name == null ? "Unknown" : name;
        }

        int getAge() {
            return age;
        }

        void setAge(int age) {
            this.age = age < 0 ? 0 : age;
        }
    }

    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Meera", "AC1001", 5000);
        System.out.println(acc.deposit(1500));
        System.out.println(acc.withdraw(10000));
        System.out.println(acc.withdraw(2000));
        System.out.println(acc.getBalance());
        acc.setOwner("Meera K");
        System.out.println(acc.getOwner() + " " + acc.getAccountNumber());

        Person p = new Person("Kiran", -5);
        System.out.println(p.getName() + " " + p.getAge());
        p.setAge(25);
        System.out.println(p.getName() + " " + p.getAge());
    }
}
