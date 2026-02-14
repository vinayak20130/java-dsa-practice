public class multilevelinheritance {
   public static void main(String[] args) {
     Dog dug= new Dog();
    dug.eat();
    dug.legs=4;
    System.out.println(dug.legs);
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
class Mammals extends Animal{
    int legs;
}
class Dog extends Mammals{
    String breed;
}