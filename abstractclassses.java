public class abstractclassses {
    public static void main(String[] args) {
        Horse mustang = new Horse();
        Mus m = new Mus();
        mustang.walk();
        mustang.eat();
        Chicken chikoo = new Chicken();
        chikoo.walk();
        chikoo.eat();
        System.out.println(mustang.color);
        mustang.changeColor();
        System.out.println(mustang.color);
    }

}

abstract class Animal {
    String color;

    Animal() {
        color = "brown";
        System.out.println("animal constructor");
    }

    void eat() {
        System.out.println("eats");
    }

    abstract void walk();
}

class Horse extends Animal {
    Horse() {
        System.out.println("Horse constructor");
    }

    void changeColor() {
        this.color = "deep black";
    }

    void walk() {
        System.out.println("walks on 4 legs");
    }
}

class Mus extends Horse {
    Mus() {
        System.out.println("Mus constructor is called");
    }

    void walk() {
        System.out.println("walks on 4 legs");
    }
}

class Chicken extends Animal {
    Chicken() {
        System.out.println("Chicken constructor");
    }

    void changeColor() {
        this.color = "brown";
    }

    void walk() {
        System.out.println("walks on 2 legs");
    }
}