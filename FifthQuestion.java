import java.util.List;

public class FifthQuestion {
    public static void main(String[] args) {
        List<Integer> heights = List.of(1,8,6,2,5,4,8,3,7);
        System.out.println(getMaxArea(heights));
    }

    public static int getMaxArea(List<Integer> heights) {
        int maxArea = 0;
        for (int i = 0; i < heights.size() - 1; i++) {
            for (int j = i + 1; j < heights.size(); j++) {
                int width = j - i;
                int height = Math.min(heights.get(i), heights.get(j));

                int area = width * height;

                if (area > maxArea) {
                    maxArea = area;
                }
            }
        }
        return maxArea;
    }
}
