public class hollowrectangle {
    public static void hollowrec(int totRow, int totCol) {
        for (int i = 0; i < totRow; i++) {
            for (int j = 0; j < totCol; j++) {
                if (i == 0 || i == totRow - 1 || j == 0 || j == totCol - 1 || j == totRow - i - 2
                        || i == j) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }

            }
            System.out.println();
        }

    }

    public static void main(String[] args) {
        hollowrec(10, 9);
    }
}
