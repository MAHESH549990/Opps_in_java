
class inheritance {

    public static void main(String[] args) {
        Dog sheru = new Dog();
        sheru.animal_voice("Bhaaa Bhaaa");
        sheru.animal_color("Black");
        System.out.println(sheru.color + "  " + sheru.voice);

        Puppy p1 = new Puppy();
        p1.animal_color("Brown");
        p1.eat();
        System.out.println(p1.color);
    }
}

class Animal {

    String color;
    String voice;

    void animal_voice(String newVoice) {
        voice = newVoice;
    }

    void animal_color(String newColor) {
        color = newColor;
    }
}

class Dog extends Animal {

    void smart() {
        System.out.print("Smart pet");
    }
}

class Puppy extends Dog {

    void eat() {
        System.out.print("Drink milk");
    }
}
