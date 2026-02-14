public class staticKeyword {
    public static void main(String[] args) {
        Student s1= new Student();
        s1. schoolName="JMD";
        Student s2=new Student ();
        System.out.println(s2.schoolName);

    }
}
class Student{
    static int calculatePercentage(int math,int phy,int chem){
        return (math+chem+phy)/3;
    }
    String name;
    int rollno;
    static String schoolName;

    void setName(String name){
        this.name=name;
    }
    String getName(){
        return this.name;
    }
}