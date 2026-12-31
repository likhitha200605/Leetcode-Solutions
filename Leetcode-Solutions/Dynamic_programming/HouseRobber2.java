package Dynamic_programming;

public class HouseRobber2 {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return nums[0];
        }
        int[] temp1 = new int[n - 1];
        int[] temp2 = new int[n - 1];
        for (int i = 0; i < nums.length; i++) {
            if (i != 0) {
                temp1[i - 1] = nums[i];
            }
            if (i != n - 1) {
                temp2[i] = nums[i];
            }
        }
        return Math.max(solve(temp1), solve(temp2));
    }

    public int solve(int[] arr) {
        int n = arr.length;
        int prev1 = arr[0];
        int prev2 = 0;
        for (int i = 1; i < n; i++) {
            int pick = arr[i];
            if (i > 1) {
                pick += prev2;
            }
            int notpick = prev1;
            int curr = Math.max(pick, notpick);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}
