import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class Demo {

    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>();

        set.add(66);

        set.add(10);
        set.add(8);

        // for (Integer value : set) {
        // System.out.println(value);
        // }

        Queue<Integer> queue = new LinkedList<>();
        queue.add(10);
        queue.add(4);

        System.out.println(queue.remove());
        System.out.println(queue.peek());
    }
}
