import java.util.LinkedList;

// or import java.util.*;
public class jcfll {
    public static void main(String[] args) {
        // create -objects int ,float, boolean -> Integer ,Float,Character
        LinkedList<Integer> ll = new LinkedList<>();
        // add
        ll.addLast(1);
        ll.addFirst(1);
        ll.add(2, 2);
        System.out.println(ll);
        // remove
        ll.removeLast();
        ll.removeFirst();
        System.out.println(ll);
    }
}
