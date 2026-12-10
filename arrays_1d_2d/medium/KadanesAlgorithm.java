package arrays_1d_2d.medium;

/*Given an integer array nums, find the subarray with the largest sum, and return its sum.

 

Example 1:

Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
Output: 6
Explanation: The subarray [4,-1,2,1] has the largest sum 6.
Example 2:

Input: nums = [1]
Output: 1
Explanation: The subarray [1] has the largest sum 1.
Example 3:

Input: nums = [5,4,-1,7,8]
Output: 23
Explanation: The subarray [5,4,-1,7,8] has the largest sum 23.
 

Constraints:

1 <= nums.length <= 105
-104 <= nums[i] <= 104 */ 

public class KadanesAlgorithm {

    static int maxSubArraySum(int[] nums)
    {
        int size = nums.length;
        
        int currMax = 0; // Stores the maximum sum of the current subarray
        int max = Integer.MIN_VALUE; // Stores the overall maximum subarray sum found so far

        for(int i = 0; i < size; i++)
        {

            // Sum obtained by adding the current element to the previous subarray
            int temp = currMax + nums[i];

            // Decide:
            // 1. Continue the previous subarray (temp)
            // 2. Start a new subarray from the current element (nums[i])
            // Choose whichever gives the larger sum
            currMax = Math.max(temp, nums[i]);

            // Update the overall maximum subarray sum
            max = Math.max(max, currMax); 
        }

        return max;

        // Time Complexity: O(n)
        // Space Complexity: O(1)
    }
    
    public static void main(String[] args)
    {
        int[] nums = {5,4,-1,7,8};

        System.out.println(maxSubArraySum(nums));
    }
}

/*
 * Story behind Kadane's Algorithm:
 *
 * Imagine you're walking on a road and collecting money.
 * Some places give you profit (+), while others cause a loss (-).
 * At every step, you have two choices:
 * 1. Keep your current bag and add today's money.
 * 2. Throw away the current bag and start a new one from today.
 * If carrying the old bag gives more money, continue with it.
 * Otherwise, start fresh because the old losses are not worth carrying.
 * After every step, remember the richest bag you've had so far.
 * At the end of the journey, that richest bag is the maximum subarray sum.
 */
