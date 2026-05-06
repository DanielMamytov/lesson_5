package kg.geeks.les5.templates;

public class Car {
    // fields / attributes - характеристики
    public int year;
    public String model;
    public double engine;
    private Person owner;

    // constructor (all-args) - сборщик
    public Car(int year, String model, double engine) {
        this.year = year;
        this.model = model;
        this.engine = engine;
    }

    public Car(int year, String model) {
        this.year = year;
        this.model = model;
    }

    // default / no-args constructor
    public Car() {
    }

    // method - функционал
    public void signal(int numberOfTimes) {
        for (int i = 0; i < numberOfTimes; i++) {
            System.out.println("Car " + this.model + " is signalling: BEEP");
        }
    }

    // overloaded methods
    public void drive(String city) {
        System.out.println("Car " + this.model + " is driving to " + city);
    }

    public void drive(String city, int speed) {
        System.out.println("Car " + this.model + " is driving to "
                           + city + " with " + speed + " km/h");
    }

    public void drive(int distance, String highway) {
        System.out.println("Car " + this.model + " is driving on "
                           + highway + " during " + distance + " km");
    }

    public void drive(float hour, String highway) {
        System.out.println("Car " + this.model + " is driving on "
                           + highway + " during " + hour + " h");
    }

    public Person getOwner() {
        return owner;
    }

    public void setOwner(Person owner) {
        this.owner = owner;
    }
}
