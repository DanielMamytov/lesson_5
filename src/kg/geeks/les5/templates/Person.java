package kg.geeks.les5.templates;

public class Person {
    private int age;
    private String name;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void setAge(int age) {
        if (age < 0) {
            System.out.println("Wrong age");
        } else {
            this.age = age;
        }
    }

    public int getAge() {
        return this.age;
    }

    public String getName() {
        return name;
    }

    public int calculateBirthYear() {
        return 2025 - this.age;
    }
}
