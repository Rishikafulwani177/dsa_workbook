
import java.util.Random;

class Solution {

    int[] original;
    Random random;

    public Solution(int[] nums) {
        original = nums.clone();
        random = new Random();
    }

    public int[] reset() {
        return original.clone();
    }

    public int[] shuffle() {

        int[] arr = original.clone();

        for (int i = arr.length - 1; i > 0; i--) {

            // Generate random index between 0 and i
            int j = random.nextInt(i + 1);

            // Swap elements
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }

        return arr;
    }
}
