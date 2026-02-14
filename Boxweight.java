public class Boxweight extends box {
    double weight;

    public Boxweight() {
        this.weight = -1;
    }

    public static void main(String[] args) {
        Boxweight bww = new Boxweight();
        System.out.println(bww.height + " " + bww.weight);
    }
}
