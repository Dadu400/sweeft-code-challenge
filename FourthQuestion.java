import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FourthQuestion {
    public static void main(String[] args) {
        System.out.println(addOne(List.of(1,2,3)));
        System.out.println(addOne(List.of(9,9,9)));
        System.out.println(addOne(List.of(9,0,9)));
    }

    public static List<Integer> addOne(List<Integer> digits) {
        List<Integer> result = new ArrayList<>();

        boolean shouldAddOne = true;
        for(int i = digits.size() - 1; i >= 0; i--) {
            if (shouldAddOne) {
                int digit = digits.get(i) + 1;
                if (digit == 10) {
                    result.add(0);
                    shouldAddOne = true;
                } else {
                    result.add(digit);
                    shouldAddOne = false;
                }
            } else {
                result.add(digits.get(i));
            }
        }
        if (shouldAddOne) {
            result.add(1);
        }

        Collections.reverse(result);
        return result;
    }
}
