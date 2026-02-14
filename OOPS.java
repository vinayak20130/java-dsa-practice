public class OOPS {
    public static void main(String[] args) {
        Pen p1 = new Pen();//object p1 is created
        p1.setColor("Blue");
        p1.SetTip(5);
        System.out.println(p1.color);
        System.out.println(p1.tip);
        p1.color = "yellow";
        System.out.println(p1.color);
        BankAccount myAcc= new BankAccount();
        myAcc.username="vinayak verma";
        myAcc.setPassword("abcdefgh");
    }
}
class BankAccount{
    public String username;
    private String password;
    public void setPassword(String pwd){
        password = pwd;
    }
}
class Pen{
    //properties
    String color;
    int tip;

    void setColor(String newColor){
        color=newColor;
    }
    void SetTip(int newTip){
        tip=newTip;
    }
}
class Student{
    String name;
    int age;
    float percentage;
    void calcPercentage(int phy,int chem,int maths){
        percentage=(phy+chem+maths)/3;
    }
}
