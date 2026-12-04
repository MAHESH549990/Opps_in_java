# OOPs in Java

> Object-Oriented Programming — practical notes with Java examples.

## Table of Contents

- [Inheritance](#1-inheritance)
- [Encapsulation](#2-encapsulation)
- [Polymorphism](#3-polymorphism)
- [Abstraction](#4-abstraction)
- [Important Keywords and Constructors](#important-keywords-and-constructors)
- [Practice Questions](#practice-questions)

## Four Pillars of OOP

| Pillar        | Purpose                            | Example                 |
| ------------- | ---------------------------------- | ----------------------- |
| Inheritance   | Reuse existing code                | Dog inherits Animal     |
| Encapsulation | Protect data                       | Private bank balance    |
| Polymorphism  | Same operation, different behavior | Different animal sounds |
| Abstraction   | Hide implementation details        | Payment interface       |

Each program below is independent. Save one example at a time as `Main.java`, then run:

```bash
javac Main.java
java Main
```

## 1. Inheritance

Inheritance allows a child class to reuse accessible members of a parent class using `extends`.

### 1.1 Single Inheritance

One child inherits one parent.

```text
Animal → Dog
```

```java
class Animal {
    void eat() {
        System.out.println("Eating food");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat();
        dog.bark();
    }
}
```

**Output:**

```text
Eating food
Dog is barking
```

### 1.2 Multiple Inheritance

Java does not support extending multiple classes. Similar behavior is achieved using multiple interfaces.

```java
interface Camera {
    void takePhoto();
}

interface MusicPlayer {
    void playMusic();
}

class Smartphone implements Camera, MusicPlayer {
    public void takePhoto() {
        System.out.println("Photo captured");
    }

    public void playMusic() {
        System.out.println("Playing music");
    }
}

public class Main {
    public static void main(String[] args) {
        Smartphone phone = new Smartphone();
        phone.takePhoto();
        phone.playMusic();
    }
}
```

**Output:**

```text
Photo captured
Playing music
```

### 1.3 Multilevel Inheritance

A class inherits another derived class.

```text
Vehicle → Car → ElectricCar
```

```java
class Vehicle {
    void start() {
        System.out.println("Vehicle started");
    }
}

class Car extends Vehicle {
    void drive() {
        System.out.println("Car is moving");
    }
}

class ElectricCar extends Car {
    void charge() {
        System.out.println("Battery charging");
    }
}

public class Main {
    public static void main(String[] args) {
        ElectricCar car = new ElectricCar();
        car.start();
        car.drive();
        car.charge();
    }
}
```

**Output:**

```text
Vehicle started
Car is moving
Battery charging
```

### 1.4 Hierarchical Inheritance

Multiple child classes inherit the same parent.

```java
class Employee {
    void work() {
        System.out.println("Employee is working");
    }
}

class Developer extends Employee {
    void code() {
        System.out.println("Writing Java code");
    }
}

class Designer extends Employee {
    void design() {
        System.out.println("Designing UI");
    }
}

public class Main {
    public static void main(String[] args) {
        Developer dev = new Developer();
        Designer designer = new Designer();
        dev.work();
        dev.code();
        designer.work();
        designer.design();
    }
}
```

**Output:**

```text
Employee is working
Writing Java code
Employee is working
Designing UI
```

### 1.5 Hybrid Inheritance

A combination of inheritance types using classes and interfaces.

```java
class Person {
    void introduce() {
        System.out.println("I am a person");
    }
}

interface Coder {
    void code();
}

interface Learner {
    void study();
}

class Student extends Person implements Coder, Learner {
    public void code() {
        System.out.println("Writing code");
    }

    public void study() {
        System.out.println("Learning Java");
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student();
        s.introduce();
        s.code();
        s.study();
    }
}
```

**Output:**

```text
I am a person
Writing code
Learning Java
```

## 2. Encapsulation

Keep data and methods together in a class and control access using private fields and public methods.

### Example: Student getters and setters

```java
class Student {
    private int rollNo;
    private String name;

    public void setRollNo(int rollNo) {
        if (rollNo > 0) {
            this.rollNo = rollNo;
        }
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student();
        s.setRollNo(101);
        s.setName("Mahesh");
        s.setRollNo(-5); // Invalid value is ignored
        System.out.println(s.getRollNo());
        System.out.println(s.getName());
    }
}
```

**Output:**

```text
101
Mahesh
```

### Practical example: Bank account

```java
class BankAccount {
    private int balance;

    public void deposit(int amount) {
        if (amount > 0) balance += amount;
    }

    public void withdraw(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Invalid withdrawal");
        }
    }

    public int getBalance() {
        return balance;
    }
}

public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.deposit(5000);
        account.withdraw(1500);
        account.withdraw(9000);
        System.out.println("Balance: " + account.getBalance());
    }
}
```

**Output:**

```text
Invalid withdrawal
Balance: 3500
```

The balance cannot be directly modified from outside the class. This simplified example uses whole currency units.

## 3. Polymorphism

One method name or interface can represent different behaviors.

### 3.1 Method Overloading (Compile-Time Polymorphism)

Same method name, different parameter lists.

```java
class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}

public class Main {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println(c.add(10, 20));
        System.out.println(c.add(10, 20, 30));
        System.out.println(c.add(2.5, 3.5));
    }
}
```

**Output:**

```text
30
60
6.0
```

Changing only the return type does not create a valid overload.

### 3.2 Method Overriding (Runtime Polymorphism)

A child class provides its own implementation of an inherited instance method.

```java
class Animal {
    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Bark");
    }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Meow");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal[] animals = {new Dog(), new Cat()};
        for (Animal animal : animals) {
            animal.sound();
        }
    }
}
```

**Output:**

```text
Bark
Meow
```

| Overloading               | Overriding            |
| ------------------------- | --------------------- |
| Different parameter lists | Same method signature |
| Resolved at compile time  | Dispatched at runtime |
| Inheritance not required  | Inheritance required  |

## 4. Abstraction

Expose what an object does while hiding unnecessary implementation details.

### 4.1 Abstract Class and Abstract Method

```java
abstract class Shape {
    abstract int area();

    void display() {
        System.out.println("Area: " + area());
    }
}

class Rectangle extends Shape {
    private int length = 10;
    private int width = 5;

    @Override
    int area() {
        return length * width;
    }
}

public class Main {
    public static void main(String[] args) {
        Shape shape = new Rectangle();
        shape.display();
    }
}
```

**Output:**

```text
Area: 50
```

An abstract class cannot be instantiated directly. It can contain both abstract and concrete methods.

### 4.2 Interface: Payment System

```java
interface Payment {
    void pay(int amount);
}

class UpiPayment implements Payment {
    public void pay(int amount) {
        System.out.println("UPI payment: " + amount);
    }
}

class CardPayment implements Payment {
    public void pay(int amount) {
        System.out.println("Card payment: " + amount);
    }
}

public class Main {
    public static void main(String[] args) {
        Payment payment = new UpiPayment();
        payment.pay(500);
        payment = new CardPayment();
        payment.pay(1000);
    }
}
```

**Output:**

```text
UPI payment: 500
Card payment: 1000
```

This is a simulation, not a real payment integration.

| Abstract class                            | Interface                                                   |
| ----------------------------------------- | ----------------------------------------------------------- |
| `extends`                                 | `implements`                                                |
| Can have constructors and instance fields | No constructors or instance fields                          |
| A class extends only one class            | A class can implement multiple interfaces                   |
| Abstract and concrete methods             | Abstract, default, static and private methods (modern Java) |

## Important Keywords and Constructors

| Keyword      | Use                                                                            |
| ------------ | ------------------------------------------------------------------------------ |
| `public`     | Accessible wherever the declaring type is accessible                           |
| `private`    | Restricts access to the declaring class and its enclosing/nested class context |
| `protected`  | Same package and subclass access, subject to Java access rules                 |
| `static`     | Belongs to the class rather than an individual object                          |
| `this`       | Refers to the current object                                                   |
| `super`      | Accesses parent-class members or constructors                                  |
| `final`      | Prevents reassignment, overriding or inheritance, depending on usage           |
| `extends`    | Inherits a class or extends an interface                                       |
| `implements` | Implements an interface                                                        |
| `abstract`   | Declares an abstract class or method                                           |

### public and static

```java
class Counter {
    public static int count = 0;

    Counter() {
        count++;
    }
}

public class Main {
    public static void main(String[] args) {
        new Counter();
        new Counter();
        System.out.println(Counter.count);
    }
}
```

**Output:** `2`

### Constructor and this

A constructor initializes an object. It has the same name as the class and no return type. A constructor is not a keyword.

```java
class Student {
    String name;
    int rollNo;

    Student() {
        this("Unknown", 0);
    }

    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    void display() {
        System.out.println(name + " - " + rollNo);
    }
}

public class Main {
    public static void main(String[] args) {
        new Student().display();
        new Student("Mahesh", 101).display();
    }
}
```

**Output:**

```text
Unknown - 0
Mahesh - 101
```

### super

```java
class Parent {
    Parent(String name) {
        System.out.println("Parent: " + name);
    }

    void show() {
        System.out.println("Parent method");
    }
}

class Child extends Parent {
    Child() {
        super("Example");
    }

    @Override
    void show() {
        super.show();
        System.out.println("Child method");
    }
}

public class Main {
    public static void main(String[] args) {
        new Child().show();
    }
}
```

**Output:**

```text
Parent: Example
Parent method
Child method
```

## Practice Questions

- [ ] Create a `Person` class and inherit it in an `Employee` class.
- [ ] Create a bank account with private balance and validated transactions.
- [ ] Overload a method to calculate the area of different shapes.
- [ ] Override a `calculateSalary()` method in different employee classes.
- [ ] Create a `Notification` interface with email and SMS implementations.
- [ ] Create a library management program using all four OOP pillars.

---

## Author

**Mahesh Bhatt**
