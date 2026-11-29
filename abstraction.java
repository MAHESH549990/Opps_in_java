
class abstraction {

    public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.walk();
        d1.role();
        System.out.println(d1.color);
    }
}

abstract class Animal {

    String color;

    Animal() {
        color = "brown";
    }

    void role() {
        System.out.println("Animal role");
    }

    abstract void walk();
}

class Dog extends Animal {

    void changeColor() {
        color = "black";
    }

    void walk() {
        System.out.println("Dog is walking their 4 legs");
    }
}
