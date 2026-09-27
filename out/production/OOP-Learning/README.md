# ☕ Java OOP Concepts

> **4 Pillars of OOP:**
> 1. **Inheritance**
> 2. **Encapsulation**
> 3. **Polymorphism**
> 4. **Abstraction**

---

## 1. 🧬 Inheritance

**Inheritance** lets the current class **use the members (variables & methods) of another class**.

It always involves **2 classes**:
- **Source class** → **Super Class** (Parent Class)
- **User class** → **Sub Class** (Child Class)

**Syntax:**
```java
public class Car extends Vehicle {
}
```
Here, `Car` (**sub class**) uses the things of `Vehicle` (**super class**).

### Rules
- Only **classes** can come after the **`extends`** keyword.
- ❌ Java does **NOT** allow **multiple inheritance** with classes:
```java
  public class Car extends Vehicle, User { }   // WRONG
```
- ✅ Multiple inheritance is possible **only with interfaces**, using the **`implements`** keyword.
- A **`final` class** (`public final class`) **cannot be a super class** of another class.

> 💡 **Quick Recall:** `extends` = **one class only** | `implements` = **many interfaces**

---

## 2. 🔒 Encapsulation

**Encapsulation** is used to **hide sensitive data**.

To encapsulate, we do **two things**:
1. Make variables **`private`**
2. Use **getters** and **setters**

- A **`private`** variable **cannot be accessed directly** from outside the class.
- We can create a **get** and **set** method for each variable separately, to access the data safely.

**`User.java`**
```java
public class User {
    private String userName;
    private String userID;
    private String email;
    private String password;

    // Getter → no parameters, only a return type
    public String getUserName() {
        return userName;
    }

    // Setter → takes a parameter, returns void
    public void setUserName(String userName) {
        this.userName = userName;
    }
}
```

**`Main.java`**
```java
public class Main {
    public static void main(String[] args) {
        User user1 = new User();
        user1.setUserName("Pasan Jayaweera");
        System.out.println("User Name : " + user1.getUserName());
    }
}
```

> 💡 **Quick Recall:** **private variables + public getters/setters** = Encapsulation

---

## 3. 🎭 Polymorphism

**Polymorphism** = **"Single interface, many forms."**

### Two Types
| Type | Also Called | How |
|------|-------------|-----|
| **Compile-time** polymorphism | **Method Overloading** | **Same method name**, but **different parameter count or types**, in the **same class** |
| **Run-time** polymorphism | **Method Overriding** | Copy a method of the **super class** into the **sub class** (same signature) and **change only the body** |

### Upcasting & Downcasting
- **Upcasting** → A **super class reference** holds a **sub class object**
  *(loku ekata podi eka danawa)*
```java
  Vehicle car1 = new Car();
```
- **Downcasting** → After upcasting, convert that object back to the sub class type
```java
  Car car = (Car) car1;
```

### Example
```java
Car car1 = new Car();
car1.carAction();          // Runs Car's method

Vehicle v1 = new Vehicle();
v1.carAction();            // Runs Vehicle's method

Vehicle newCar = new Car(); // Single interface, many forms
newCar.carAction();        // Polymorphism → runs Car's (overridden) method
newCar.userName();         // Not overridden → runs Vehicle's (super class) method
```

> 💡 **Quick Recall:** **Overloading = compile time** | **Overriding = run time**

---

## 4. 🎨 Abstraction

**Abstraction** is the process of **hiding certain details** and **showing only the essential information** to the user.
👉 The user only sees the **method** and knows some process happens, but **does not see how** it happens.

There are **two ways** to achieve abstraction:
1. **Abstract classes** → using the **`abstract`** keyword
2. **Interfaces** → using the **`interface`** keyword

---

### Part 1: Abstract Class

- An **abstract class** can have **abstract methods**, **normal methods**, or **both**.
- ❌ We **cannot create objects** from an abstract class.
- **Abstract methods** can only exist **inside an abstract class**.
- Abstract methods **cannot have a body** (only the **method signature**).
- **`abstract`** is a **non-access modifier**.
- The **body** is written in a **sub class** by **inheriting** the abstract class.
- So, to use an abstract class, **another class must inherit (`extends`) it**.

**Abstract Class (Super Class)**
```java
abstract public class Animals {

    public abstract void makeSound(); // only method signature

    public void eat() {
        System.out.println("Eating");
    }
}
```

**Inherited Class (Sub Class)**
```java
public class Peacock extends Animals {

    public void makeSound() {
        System.out.println("Yoho....");
    }
}
```
- Inside the sub class, **override** the abstract method.
- When overriding, write it as a **normal method** → just **remove the `abstract` keyword**.

**Main**
```java
public class Main {
    public static void main(String[] args) {
        Peacock peac1 = new Peacock();
        peac1.makeSound();
    }
}
```

---

### Part 2: Interfaces

**Syntax:**
```java
public interface Animal {
}
```

#### Methods inside an Interface
- A method with **only a signature** → automatically **`public abstract`** (no need for the `abstract` keyword).
- A method **with a body** using a supported modifier like **`default`**, **`static`**, or **`private`** → **NOT abstract**.

```java
interface Vehicle {
    void move();                 // → automatically abstract
}

interface Vehicle {
    default void move() {        // → NOT abstract
        System.out.println("Vehicle is moving");
    }
}
```

#### Variables inside an Interface
- A **`final`** variable means its **value cannot be changed** again.
- Interface variables are automatically **`public static final`**.
- ❌ We **cannot** make interface variables **non-final**.

```java
interface Vehicle {
    int wheels = 4;
}
// Java treats it as:
interface Vehicle {
    public static final int wheels = 4;
}
```

#### Implementing an Interface
- ❌ We **cannot** use **`extends`** to inherit an interface into a class.
- ✅ We **must** use **`implements`**.

```java
public interface Fruits {
    public void eat();                     // abstract

    public default void buy() {            // not abstract
        System.out.println("I am gonna buy a fruit.");
    }

    String name = "Pasan";                 // public static final
}
```

```java
public class Mango implements Fruits {

    public void sell() {
        System.out.println("I am selling the Mango.");
    }

    public void eat() {
        System.out.println("I am eating...");
    }
}
```

```java
public class Main {
    public static void main(String[] args) {

        Fruits fru1 = new Mango();   // Upcasting
        fru1.eat();
        fru1.buy();
        // fru1.sell();  ❌ Not available through a Fruits reference

        Mango newMan = new Mango();
        newMan.eat();
        newMan.buy();
        newMan.sell();
    }
}
```

---

### ✅ `extends` vs `implements` Rules
*(Here `Fruit` = class, `Buyer` & `Seller` = interfaces)*

| Code | Result |
|------|--------|
| `class Mango extends Fruit {}` | ✅ Correct |
| `class Mango extends Fruit, Plant {}` | ❌ Wrong (multiple classes) |
| `class Mango implements Buyer {}` | ✅ Correct |
| `class Mango implements Buyer, Seller {}` | ✅ Correct |
| `class Mango extends Fruit implements Buyer, Seller {}` | ✅ Correct |

> 💡 **Quick Recall:**
> - **One `extends`** only (classes)
> - **Many `implements`** allowed (interfaces)
> - **Both together** is allowed → `extends` first, then `implements`

---

## 🧠 Final Summary

| Pillar | One-Line Meaning | Key Words |
|--------|------------------|-----------|
| **Inheritance** | Use another class's members | `extends`, `implements` |
| **Encapsulation** | Hide sensitive data | `private`, getters, setters |
| **Polymorphism** | One interface, many forms | Overloading, Overriding, Upcasting |
| **Abstraction** | Hide details, show only essentials | `abstract`, `interface` |