public class Polymorphism {
    public static void main(String[] args) {
        Calculator c1=new Calculator();
        
        
        System.out.println(c1.sum(1, 2));
        System.out.println(c1.sum((float)1.5,(float)2.5));
        System.out.println(c1.sum(1,2,3));
        Dog d=new Dog();
        d.eat();

    }
}
//method overloading
class Calculator{
    int sum(int a,int b){
        return a+b;
    }
    float sum(float a,float b){
        return a+b;
    }
    int sum(int a ,int b,int c){
        return a+b+c;
    }
}
//method overriding
class Animal{
    void eat(){
        System.out.println("eats anything");
    }

}
class Dog{
    void eat(){
        System.out.println("eats grass");
    }
}