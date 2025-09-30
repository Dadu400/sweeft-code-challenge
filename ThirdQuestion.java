import java.util.ArrayList;
import java.util.List;

public class ThirdQuestion {

    public static void main(String[] args) {
        List<Integer> a = List.of(2, 3);
        List<Integer> b = List.of(1,2);

        List<Integer> result = mergeSortedArray(a, b);

        System.out.println(result);
    }

    public static List<Integer> mergeSortedArray(List<Integer> a, List<Integer> b) {
        int i = 0;
        int j = 0;

        List<Integer> result = new ArrayList<>();

        while (i < a.size() || j < b.size()) {
            System.out.println(String.format("%d %d", i, j));
            boolean isAFinished = i == a.size();
            boolean isBFinished = j == b.size();

            if (!isAFinished && (isBFinished || a.get(i) < b.get(j))) {
                result.add(a.get(i));
                i++;
            } else {
                result.add(b.get(j));
                j++;
            }
        }
        return result;
    }

}
