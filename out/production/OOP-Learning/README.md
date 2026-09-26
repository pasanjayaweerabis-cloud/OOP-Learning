# OOP Concept
1. Inheritance
2. Encapsulation
3. Polymorphism
4. Abstraction
  

## 1. Inheritance

Syntax,<br>
public class Car extends Vehicle {
}
- in the java we can not do multiple inheritance
  - wrong - public class Car extends Vehicle , User {
    }
- Use stuffs in another class inside current Class
  <br><br>
- Involving 2 classes and ,<br>
  - Source Class = Super Class (Parent Class)
  - User Class = Sub Class (Child Class)
  <br><br>
- We use this concept as , ( Inheriting )
  - Class B <b>extends</b> Class A <br>
  (here Class B use the things of Class A)
  - Important - In Java multiclass inheriting (extending) 
  is not allowed.(class C extend A,C wrong)
  - After extend keyword we can use Classes only.
- We can only use as multiple interfaces only 
- If a Class is a final (public final class ) then it
can not be a super class of another class.

- To inherit multiple interfaces we use implement key word.

## 2. Encapsulation
- This use for the Hide Sensitive Data.
- There have two things we do for this when Encapsulate,
  1. Verifiable make as private
  2. Use getters and setters
- When a make a variable as private we can not access that in normal way.
- We can Ser get and set method specifically or once we can access all the data too
- Example Structure,
<br><br>
  - Under User.java class,<br><br>
    public class User {<br>
    private String userName;<br>
    private String userID;<br>
    private String email;<br>
    private String password;
    <br>


// Getting , no need parameters just need return type<br>
    public String getUserName(){<br>
         return  userName;<br>
     }

// Setting<br>
    public void setUserName(String userName){<br>
        this.userName = userName;<br>
        System.out.println(userName);<br>
        System.out.println(this.userName);<br>
    }


}
    
  - Under Main.java class,<br><br>
    public class Main {<br>
    public static void main(String[] args) {<br>
    User user1 = new User();<br>
    user1.setUserName("Pasan Jayaweera");<br>
    System.out.println("User Name : " + user1.getUserName());<br>
    }
    }


## 3. Polymorphism

- Single interface many forms 
- <b>Method overloading</b>, means make many methods from same name but different parameter count or types in same Class.
- <b>Method overriding</b>, means copy a method of the super class and it paste in the sub class and just change the body.
- <b>Up casting</b> - Vehicle car1 = new Car(); (Make an subClass object referencing Super Class)(loku ekata podi eka danawa)
- <b>Down casting</b> - Car car = (Car)car1  (After upcasting we can do downcastinf that already created object like this);
- There have two types or Polymorphism
  1. Compile time polymorphism (Method Overloading)
  2. Run Time polymorphism (Method OverRiding)
  - Example Structure,<br>
    - Car car1 = new Car();<br>
      car1.carAction();<br><br>

      Vehicle v1 = new Vehicle();<br>
      v1.carAction();<br><br>

      Vehicle newCar = new Car(); // Single Interface and many forms<br>
      newCar.carAction();// This is Polymorphism, Run Car()<br>
      newCar.userName();// Run Vehicle (Super Class)<br>


## 4. Abstraction
Part 1,(Abstract Class)
- Abstraction is Process of hiding certain data and showing only essential data to user
- Like, User only see the method and know  there have some process but user not sea the process 
- There have two things to reach for Abstraction,
  1. using Abstract class (use abstract keyword in a class)
  2. using Interfaces (public interface making(); ) ,(Interfaces haven't body)
- Abstract Class, means a class with abstract methods or mix of both abstract and normal methods
- We can't make objects from any abstract class...
- We can use abstract methods only inside an abstract class.
- Abstract Methods can not have a body. 
- abstract is a non-access modifier.
- We keep that body in a subclass as making inherit.
- To access an abstract class we must be an inherit from another class.becuase body placed in another class of that abstract methods.
- Example ,
  - Abstracted Class,(Super Class)
    abstract public class Animals{

    public abstract void makeSound();//only method signature

    public void eat(){
    System.out.println("Eating");
    }

    }
  - Inherited Class, (Sub Class)
    public class Peacock extends Animals{

    public void makeSound(){
    System.out.println("Yoho....");
    }

    }
- Inside the Sub class override the abstract method where declared in abstract class before.
- When override it inside the inherited subclass just declare as a normal method what is remove that abstract keyword from that method signature.
- public class Main {
  public static void main(String[] args) {

  Peacock peac1 = new Peacock();
  peac1.makeSound();

Part 2,(Interfaces)
- Syntax,
  - public interface Animal{
    }
- final varible means we can not change value again.
- Inside the interface , 
  - If we dicrelar a method signature in an interface it will become a abstracted method and no need to use abstrac key word.
  - But , if we create a method with a body and relavent upported modifier such as default, static, or private then it is not abstracted method.
  - Example , 
    - Abstracted
      interface Vehicle {
      void move();
      }
    - Not Abstracted
      interface Vehicle {
      default void move() {   // not abstract
      System.out.println("Vehicle is moving");
      }
      }
    - Simpley,
      - void move(); → automatically abstract
      - default void move() { ... } → not abstract
      
  - We can declare the varibles in Inteface those variables become final automatically.
    - Interface variable → automatically public static final.
    - interface Vehicle {
      int wheels = 4;
      }
    - Java automatically treats it as:

     interface Vehicle {
     public static final int wheels = 4;
     }
  - We can not make interface variables as non-final variable.

- Interface method without a body → automatically public abstract.
- Interface variable → automatically public static final.
- to inherit Interface we can not use extends keyword.
- We must use , implements keyword.

- public class Main {
  public static void main(String[] args) {

  Fruits fru1 = new Mango();

  fru1.eat();
  fru1.buy();

  Mango newMan = new Mango();

  newMan.eat();
  newMan.buy();
  newMan.sell();

- public interface Fruits {
  public void eat();

  public default void buy(){
  System.out.println("I am gonna buy a fruit.");
  }

  String name = "Pasan";

}

- public class Mango implements Fruits {
  public void sell(){
  System.out.println("I am selling the Mango.");
  }

  public void eat(){
  System.out.println("I am eating...");
  }

}

- We can not do multiple extends for classes
- We can do multiple implements for interfaces
- We can do one extends and also multiple implements interfaces

- Examples,
  - public class Mango extends Fruits{} Correct
  - public class Mango extends Fruits,Buyers{} Wrong
  - public class Mango implements Fruits{} Correct
  - public class Mango implements Fruits,Buyers Correct
  - public class Mango extends Fruits implements Buyers,Sellers Correct
