public class FirstQuestion {
    public static void main(String[] args) {
        System.out.println(canBePalindromeByRemovingOne("dadad")); // True
        System.out.println(canBePalindromeByRemovingOne("dadad")); // True
        System.out.println(canBePalindromeByRemovingOne("abcd")); // False
        System.out.println(canBePalindromeByRemovingOne("")); //
        System.out.println(canBePalindromeByRemovingOne(""));
        System.out.println(canBePalindromeByRemovingOne("abvcaicba")); // False
    }

    public static boolean canBePalindromeByRemovingOne(String s) {
        int i = 0;
        int j = s.length() - 1;

        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                boolean firstVariantIsPalindrome = isPalindrome(s, i+1, j);
                boolean secondVariantIsPalindrome = isPalindrome(s, i, j-1);

                boolean canBePalindrome = firstVariantIsPalindrome || secondVariantIsPalindrome;
                if (canBePalindrome) {
                    return true;
                }
                return false;
            }
            i++;
            j--;
        }

        return true;
    }

    public static boolean isPalindrome(String s, int i, int j ) {
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
