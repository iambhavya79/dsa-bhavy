package dsa_pattern_vise.two_pointers;

public class two_sum {

    public static void main(String[] args) {

        int nums[] = {1, 2, 3, 4, 6};
        int target = 6;

        int ans[] = twoSum(nums, target);

        System.out.println("[" + ans[0] + ", " + ans[1] + "]");
    }

    static int[] twoSum(int[] nums, int target) {

        int i = 0;
        int j = nums.length - 1;

        while (i < j) {

            int sum = nums[i] + nums[j];

            if (sum == target) {
                return new int[]{i, j};
            }
            else if (sum > target) {
                j--;
            }
            else {
                i++;
            }
        }

        return new int[]{-1, -1};
    }
}

