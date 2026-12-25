package striversheet.arrays.easy;

import java.util.Arrays;

public class array_sorting {

    static int[] sortArray(int[] nums) {

        int n = nums.length;

        for (int i = 0; i < n - 1; i++) {

            for (int j = i + 1; j < n; j++) {

                if (nums[i] > nums[j]) {

                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                }
            }
        }

        return nums;
    }

    public static void main(String[] args) {

        int arr[] = {5, 2, 3, 1};

        System.out.println(Arrays.toString(sortArray(arr)));
    }
}