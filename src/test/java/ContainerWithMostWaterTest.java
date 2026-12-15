import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

 class ContainerWithMostWaterTest {

        private final ContainerWithMostWater solution =
                new ContainerWithMostWater();

        @Test
        void twoElements() {
            assertEquals(1, solution.maxArea(new int[]{1, 1}));
        }

        @Test
        void zeroHeights() {
            assertEquals(0, solution.maxArea(new int[]{0, 0}));
        }

        @Test
        void increasingHeights() {
            assertEquals(6, solution.maxArea(new int[]{1, 2, 3, 4, 5}));
        }

        @Test
        void decreasingHeights() {
            assertEquals(6, solution.maxArea(new int[]{5, 4, 3, 2, 1}));
        }

        @Test
        void equalHeights() {
            assertEquals(12, solution.maxArea(new int[]{4, 4, 4, 4}));
        }

        @Test
        void mixedHeights() {
            assertEquals(49, solution.maxArea(
                    new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));
        }

        @Test
        void customExample() {
            assertEquals(35, solution.maxArea(
                    new int[]{5, 8, 1, 3, 9, 10, 7}));
        }

        @Test
        void zerosBetweenHeights() {
            assertEquals(20, solution.maxArea(
                    new int[]{5, 0, 0, 0, 5}));
        }

        @Test
        void maximumConstraints() {
            int[] height = new int[100_000];
            height[0] = 10_000;
            height[99_999] = 10_000;

            assertEquals(999_990_000, solution.maxArea(height));
        }
 }

