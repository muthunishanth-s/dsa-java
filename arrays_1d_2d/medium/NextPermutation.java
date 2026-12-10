package arrays_1d_2d.medium;

import java.util.Arrays;

/*

Given an integer array nums, rearrange it into the next lexicographically greater permutation. 
If no greater permutation exists, rearrange it into ascending order. Modify the array in-place using constant extra space.

For example, 
for arr = [1, 2, 3], the following are all the permutations of arr: [1, 2, 3], [1, 3, 2], [2, 1, 3], [2, 3, 1], [3, 1, 2], [3, 2, 1].

Examples:

The next permutation of arr = [1, 2, 3] is [1, 3, 2].
The next permutation of arr = [2, 3, 1] is [3, 1, 2].
The next permutation of arr = [3, 2, 1] is [1, 2, 3] because [3, 2, 1] does not have a lexicographical larger rearrangement.

Example 1:
Input: nums = [1,2,3]
Output: [1,3,2]

Example 2:
Input: nums = [3,2,1]
Output: [1,2,3]

Example 3:
Input: nums = [1,1,5]
Output: [1,5,1]

Constraints:
    1 <= nums.length <= 100
    0 <= nums[i] <= 100
*/

public class NextPermutation {

    static void nextPermutation(int[] arr)
    {
        int size = arr.length;

        boolean found = false;
        int i = size - 1;
        while(i >= 1)
        {
            if(arr[i] > arr[i - 1])
            {
                found = true;
                break;
            }

            i--;
        }

        // if Last Permutation
        if(!found)
        {
            toolkit.ArrayUtils.reverseArray(arr, 0, size - 1);
            return;
        }

        int nextMaxIndex = i;
        for(int j = i + 1; j < size; j++)
        {
            if(arr[j] > arr[i - 1] && arr[j] < arr[nextMaxIndex])
            {
                nextMaxIndex = j;
            }
        }

        toolkit.ArrayUtils.swapArrayElement(arr, i - 1, nextMaxIndex);

        toolkit.ArrayUtils.reverseArray( arr, i, size - 1);

        // Time Complexity: O(n)
        // Space Complexity: O(1)

    }
    
    public static void main(String[] args) {
        int[] arr = {2, 1, 3, 4};

        nextPermutation(arr);

        System.out.println(Arrays.toString(arr));
    }
}
