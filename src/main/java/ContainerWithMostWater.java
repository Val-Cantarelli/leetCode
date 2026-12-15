public class ContainerWithMostWater {
    public int maxArea(int[] height) {
        int i = 0;
        int j = height.length - 1;
        int maxArea = 0;
        while (i != j) {
            int base = j - i;
            int h = Math.min(height[i], height[j]);
            int currentArea = base * h;
            if (currentArea > maxArea) maxArea = currentArea;
            if (height[i] >= height[j]) {
                j--;
            } else i++;
        }
        return maxArea;
    }
}


