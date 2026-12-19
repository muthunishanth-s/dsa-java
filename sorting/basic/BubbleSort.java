package sorting.basic;

import java.util.Arrays;

public class BubbleSort {

    public static void sort(int[] arr)
    {
        for (int i = 0; i < arr.length - 1; i++) 
        {
            boolean misMatch = false;
            for(int j = 0; j < arr.length - i - 1; j++)
            {
                if(arr[j] > arr[j + 1])
                {
                    toolkit.ArrayUtils.swapArrayElement(arr, j, j + 1);

                    misMatch = true;
                }
            }

            if(!misMatch) break;
        }
    }
    
    public static void main(String[] args) {
        int[] arr = new int[]{3, 1, 6, 3, 5, 6, 2, 9, 1, 7};

        sort(arr);

        System.out.println(Arrays.toString(arr));
    }
}
