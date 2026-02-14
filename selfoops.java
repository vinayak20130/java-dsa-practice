public class selfoops {
    public static void main(String[] args) {
        student vinayak = new student(33, "vinayakverma", 88);
        System.out.println(vinayak.nam);
    }
}

class student {
    int roll;
    String nam;
    int marks;

    student(int roll, String name, int marks) {
        this.roll = roll;
        this.nam = name;
        this.marks = marks;
    }
}