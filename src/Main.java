import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {


        //Abstraction

        // Classes inherit
        Students s1 = new Students();
        s1.studentName();
        s1.status();

        // Interfaces inherit
        State st1 = new State();
        st1.acsesPresident();
        st1.countryStatus();
        st1.pain();














//      // Polymorphism
//
//      //Method Over Loading
//      Books b2 = new Books();
//      b2.read();
//      b2.read("pasan","jagath");
//      b2.read(2,4);
//
//      //Method Overriding
//      Books b1 = new AbaYaluwo(); // Up-casting
//      b1.read();
//
//      AbaYaluwo a1 = (AbaYaluwo) b1; // Down-casting











//      //Encapsulation
//      AbaYaluwo a1 = new AbaYaluwo();
//
//      a1.setBookname("Sherlock Holmes");
//
//        System.out.println(a1.getBookname());


      // Inheritance
//    Books b1 = new Books();
//    b1.read();
//
//    AbaYaluwo aba = new AbaYaluwo();
//    aba.fewRead();
//    aba.read();























//    Fruits fru1 = new Mango();
//
//    fru1.eat();
//    fru1.buy();
//
//    Mango newMan = new Mango();
//
//    newMan.eat();
//    newMan.buy();
//    newMan.sell();
//
//
//        LocalDate date = LocalDate.now();
//        System.out.println(date);
//        LocalTime time = LocalTime.now();
//        System.out.println(time);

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

