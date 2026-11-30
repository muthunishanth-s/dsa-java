package arrays_1d_2d.hard;

/*
    Given an array nums of n integers, return an array of all the unique quadruplets [nums[a], nums[b], nums[c], nums[d]] such that:

    1. 0 <= a, b, c, d < n
    2. a, b, c, and d are distinct.
    3. nums[a] + nums[b] + nums[c] + nums[d] == target

    You may return the answer in any order.
*/

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

class FourSum {

    static List<List<Integer>> fourSum(int[] nums, int target) {
        int size = nums.length;
        if(size < 4) return new ArrayList<>();

        List<List<Integer>> answer = new ArrayList<>();
        Arrays.sort(nums);
        for(int i = 0; i < size - 3; i++)
        {
            if(i > 0 && nums[i] == nums[i - 1]) continue;

            for(int j = i + 1; j < size - 2; j++)
            {
                if(j > i + 1 && nums[j] == nums[j - 1]) continue;

                int k = j + 1;
                int l = size - 1;

                while(k < l)
                {
                    long sum = (long) nums[i] + nums[j] + nums[k] + nums[l];

                    if(sum == target)
                    {
                        answer.add(Arrays.asList(nums[i], nums[j], nums[k], nums[l]));

                        while(k < l && nums[k] == nums[k + 1]) { k++; }
                        while(k < l && nums[l] == nums[l - 1]) { l--; }

                        k++;
                        l--; 
                    }
                    else if(sum < target)
                    {
                        k++;
                    }
                    else
                    {
                        l--;
                    }
                }
            }
        }

        return answer;
    }

    public static void main(String[] args) {
        
        int[] nums = {1,0,-1,0,-2,2};
        int target = 0;

        System.out.println(fourSum(nums, target));
    }
}