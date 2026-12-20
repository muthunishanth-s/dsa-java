package arrays_1d_2d.medium;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class FindRepeatAndMiss {

    public static int[] find(int[] arr)
    {
        int dup = 0;
        Set<Integer> set = new HashSet<>();

        for(int num : arr)
        {
            if(set.contains(num))
            {
                dup = num;
            }
            else
            {
                set.add(num);
            }
        }

        int xor1 = 0;
        int xor2 = 0;
        int k = 1;
        for(int num : set)
        {
            xor1 ^= num;
            xor2 ^= k;
            k++;
        }

        xor2 ^= k;

        return new int[]{(xor1 ^ xor2), dup};
    }
    public static void main(String[] args) {
        
        int[] arr = new int[]{3, 5, 4, 1, 1};

        System.out.println(Arrays.toString(find(arr)));
    }
}
