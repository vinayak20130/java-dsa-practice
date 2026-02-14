public class constructor {
    public static void main(String[] args) {
     Student s3 =new Student("Vinayak");
        Student s1 =new Student();
        Student s2=new Student(123);
        System.out.println(s3.name);
    }
    

}
    class Student{
        String name;
        int rollno;
//this is constructor
        Student(){
           // this.name=name;
           System.out.println("constructor is called...");
        }
         Student(String name){
              this.name=name;
         }
         Student(int rollno){
            this.rollno=rollno;
       }
    }
