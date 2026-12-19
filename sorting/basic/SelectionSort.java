package sorting.basic;

import java.util.Arrays;

public class SelectionSort {

    public static void sort(int[] arr)
    {
        if(arr.length == 1) return;

        for(int i = 0; i < arr.length - 1; i++)
        {
            int minIndex = i;
            for(int j = i + 1; j < arr.length; j++)
            {
                if(arr[minIndex] > arr[j])
                {
                    minIndex = j;
                }
            }

            if(minIndex != i)
            {
                toolkit.ArrayUtils.swapArrayElement(arr, i, minIndex);
                
            }
        }
    }
    
    public static void main(String[] args) {
        int[] arr = new int[]{3, 1, 6, 3, 5, 6, 2, 9, 1, 7};

        sort(arr);

        System.out.println(Arrays.toString(arr));
    }
}
