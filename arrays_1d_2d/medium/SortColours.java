package arrays_1d_2d.medium;

import java.util.Arrays;

/*
 
You are given an array nums with n objects colored red, white, or blue, sort them in-place so that objects of the same color are adjacent, with the colors in the order red, white, and blue.

We will use the integers 0, 1, and 2 to represent the color red, white, and blue, respectively.

You must solve this problem without using the library's sort function.

 

Example 1:

Input: nums = [2,0,2,1,1,0]
Output: [0,0,1,1,2,2]

Explanation:
The array has two 0s, two 1s, and two 2s. Sorting them in-place places all 0s first, then all 1s, then all 2s.

Example 2:
Input: nums = [2,0,1]
Output: [0,1,2]

Explanation:
The array has one each of 0, 1, and 2, arranged in-place in the order 0, 1, 2.


Constraints:
    n == nums.length
    1 <= n <= 300
    nums[i] is either 0, 1, or 2.

*/
public class SortColours {

    static void sortColors(int[] nums) {

        int[] arr = new int[3];

        for(int i = 0; i < nums.length; i++)
        {
            arr[nums[i]]++;
        }

        int k = 0;
        for(int i = 0; i < 3; i++)
        {
            int temp = arr[i];
            while(temp-- > 0)
            {
                nums[k++] = i;
            }
        }

        // Time Complexity: O(n)
        // Space Complexity: O(1)
    }

    public static void main(String[] args) {
        
        int[] nums = {2, 0, 2, 1, 1, 0};

        sortColors(nums);

        System.out.println(Arrays.toString(nums));

    }
    
}
