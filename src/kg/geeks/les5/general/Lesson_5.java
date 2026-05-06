package kg.geeks.les5.general;

import kg.geeks.les5.templates.Car;
import kg.geeks.les5.templates.Person;

public class Lesson_5 {
    public static void main(String[] args) {
        int number = 65;
        System.out.println(number);
        Car myCar = new Car(2020, "BMW X7", 3.8);
        System.out.println(myCar);
        System.out.println("YEAR: " + myCar.year + " MODEL: " + myCar.model
                           + " ENGINE: " + myCar.engine);

        Car bestCar = new Car(2009, "Toyota Prius", 2.2);
        System.out.println("YEAR: " + bestCar.year + " MODEL: " + bestCar.model
                           + " ENGINE: " + bestCar.engine);

        bestCar.drive("Kant");
        myCar.drive("Naryn");
        myCar.signal(4);
        bestCar.drive("Osh", 90);
        myCar.drive(200, "A305");
        myCar.drive(1.5f, "A305");

        Car friendsCar = new Car(2000, "Audi A8");
        friendsCar.engine = 1.8;
        System.out.println("YEAR: " + friendsCar.year + " MODEL: " + friendsCar.model
                           + " ENGINE: " + friendsCar.engine);

        Car someCar = new Car();
        someCar.model = "Kia K5";
        someCar.year = 2018;
        someCar.engine = 2.0;
        System.out.println("YEAR: " + someCar.year + " MODEL: " + someCar.model
                           + " ENGINE: " + someCar.engine);

        Person myFriend = new Person("Jim", 25);
        myFriend.setAge(-30);
        System.out.println("NAME: " + myFriend.getName() + " AGE: " + myFriend.getAge()
                           + " BIRTH YEAR: " + myFriend.calculateBirthYear());

        friendsCar.setOwner(myFriend);
        System.out.println("YEAR: " + friendsCar.year + " MODEL: " + friendsCar.model
                           + " ENGINE: " + friendsCar.engine
                           + " OWNER: " + friendsCar.getOwner().getName());
        bestCar.setOwner(myFriend);

        // Person me = new Person("Jane", 40);
        //         a = b
        myCar.setOwner(new Person("Jane", 40));

        someCar.setOwner(myCar.getOwner());
        System.out.println("End of program");
    }
}
