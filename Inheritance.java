public class Inheritance {
    public static void main(String[] args) {
        Fish f1 = new Fish();
        f1.eat();
    }
    
}
class Animal{
        String color;
        void eat(){
            System.out.println("eats");
        }
        void breathe(){
            System.out.println("breathes air");
        }
    }
    class Fish extends Animal{
        int fins;
        void swim(){
            System.out.println("swims");
        }
    }