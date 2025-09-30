import java.util.*;

public class SecondQuestion {
    // WIP - Work In Progress
    public static void main(String[] args) {
        System.out.println(generateParentheses(2));
    }

    public static Set<String> generateParentheses(int n) {
        if (n == 0) {
            return Collections.emptySet();
        }
        if (n == 1) {
            return Collections.singleton("{}");
        }

        Set<String> childVariants = generateParentheses(n-1); // n=3,
        List<String> currentVariants = new ArrayList<>();

        for (String childVariant : childVariants) {
            currentVariants.add("{}" + childVariant);
            currentVariants.add("{" + childVariant + "}");
            currentVariants.add(childVariant + "{}");
        }

        return new HashSet<>(currentVariants);
    }
}
