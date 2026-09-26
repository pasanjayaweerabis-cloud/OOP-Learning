import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

    Fruits fru1 = new Mango();

    fru1.eat();
    fru1.buy();

    Mango newMan = new Mango();

    newMan.eat();
    newMan.buy();
    newMan.sell();

        LocalDate date = LocalDate.now();
        System.out.println(date);
        LocalTime time = LocalTime.now();
        System.out.println(time);

//        LocalDateTime and like that stuffs also have























//    Peacock peac1 = new Peacock();
//    peac1.makeSound();




























        // Vehicle - reference
        // best1 - object name
        // new Car() - create new car object


//        Vehicle best1 = new Vehicle();// creating a vehicle object
//        Vehicle car1 = new Car();//Upcasting (Loku ekata podi eka danawa)     // here creating a car object
//        Car car = (Car)car1; // downCasting

//        Car car1 = new Car();
//        car1.carAction();
//
//        Vehicle v1 = new Vehicle();
//        v1.carAction();
//
//        Vehicle newCar = new Car(); // Single Interface and many forms
//        newCar.carAction();// This is Polymorphism, Run Car()
//        newCar.userName();// Run Vehicle (Super Class)






    }
}

