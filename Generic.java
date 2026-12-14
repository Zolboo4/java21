import java.util.List;
import java.util.ArrayList;

public class Generic {

    public static void main(String[] args) {
        List<?> a = new ArrayList<String>();

        List<String> keywords = new ArrayList<>();
        keywords.add("java");
        printList(keywords);

        List<? extends Number> list = new ArrayList<Integer>();

    }

    public static void printList(List<?> list) {
        for (Object x : list)
            System.out.println(x);

    }

    public static long total(List<? extends Number> list) {
        long count = 0;
        for (Number number : list)
            count += number.longValue();
        return count;
    }

}
