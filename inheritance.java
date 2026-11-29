
class inheritance {

    public static void main(String[] args) {
        Dog sheru = new Dog();
        sheru.animal_voice();
        sheru.animal_color("Black");

        System.out.println(sheru.color);

        Puppy p1 = new Puppy();
        p1.animal_color("Brown");
        p1.eat();
        System.out.println(p1.color);
    }
}

class Animal {

    String color;

    void animal_voice() {
        System.out.print("anicaml is telling something..");
    }

    void animal_color(String newColor) {
        color = newColor;
    }
}

class Dog extends Animal {

    void smart() {
        System.out.print("Smart pet");
    }

    void animal_voice() {
        System.out.print("Bhawuuuuuuuuuuuuu");
    }
}

class Puppy extends Dog {

    void eat() {
        System.out.print("Drink milk");
    }
}
