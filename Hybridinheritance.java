public class Hybridinheritance {
    public static void main(String[] args) {
        
    }
    
}
class Animal{
    String color;
    void eat(){
        System.out.println("eats");
    }

}
class Fish extends Animal{
    int fins;
    void swim(){
        System.out.println("swims");
    }
}

        class Tuna extends Fish{

        }

        class Shark extends Fish{

        }

class Bird extends Animal{
    int wings;
    void flies(){
        System.out.println("flies");
    }
}
class Peacock extends Bird{

}
class Mammal extends Animal{

}
        class Dog extends Mammal{

        }
        class Cat extends Mammal{

        }
        class Humans extends Mammals{

        }