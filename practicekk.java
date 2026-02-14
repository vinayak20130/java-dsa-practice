import java.util.ArrayList;
import java.util.List;

public class practicekk {
    public static void main(String[] args) {
        System.out.println(getMinLength(new int[] { 1, 1, 2, 3 })); // Expected output: 1
        System.out.println(getMinLength(new int[] { 2, 2, 2, 2 })); // Expected output: 2
        System.out.println(getMinLength(new int[] { 1, 1, 3 })); // Expected output based on problem statement
    }

    public static int getMinLength(int[] arr) {
        List<Integer> list = new ArrayList<>();
        for (int num : arr) {
            if (num != 0) {
                list.add(num);
            }
        }

        while (true) {
            boolean madeReduction = false;

            for (int i = 0; i < list.size() - 1; i++) {
                if (list.get(i) > 0 && list.get(i + 1) > 0) {
                    if (list.get(i).equals(list.get(i + 1))) {
                        // If both numbers are the same, remove both
                        list.remove(i + 1);
                        list.remove(i);
                    } else {
                        // Perform the operation that results in the smaller number
                        list.set(i, Math.min(list.get(i) % list.get(i + 1), list.get(i + 1) % list.get(i)));
                        // Remove the second number
                        list.remove(i + 1);
                    }
                    madeReduction = true;
                    break;
                }
            }

            if (!madeReduction) {
                break;
            }
        }

        return list.size();
    }
}
