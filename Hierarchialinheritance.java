public class Hierarchialinheritance {
    public static void main(String[] args) {
        Bird arrow = new Bird();
        arrow.eat();
        Fish shiny=new Fish();
        shiny.eat();
        arrow.flies();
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
class Bird extends Animal{
    int wings;
    void flies(){
        System.out.println("flies");
    }
}