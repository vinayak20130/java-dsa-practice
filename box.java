public class box {
    double length;
    double width;
    double height;

    public static class Boxweight extends box {
        double weight;

        public Boxweight() {
            this.weight = -1;
        }
    }

    box() {
        this.height = -1;
        this.length = -1;
        this.width = -1;

    }

    box(double side) {
        this.height = side;
        this.length = side;
        this.width = side;

    }

    box(double length,
            double width,
            double height) {
        this.height = height;
        this.length = length;
        this.width = width;

    }

    public void information() {
        System.out.println("Running the box");
    }

    public static void main(String[] args) {
        box box1 = new box();
        System.out.println(box1.length + " " + box1.width + " " + box1.height);
        box box2 = new box(5);
        System.out.println(box2.length + " " + box2.width + " " + box2.height);
        box2.information();
        Boxweight bw = new Boxweight();
        System.out.println(bw.weight + " " + bw.height);

    }
}
