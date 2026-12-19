package sorting.basic;

import java.util.Arrays;

public class InsertionSort {

    public static void sort(int[] arr)
    {
        for(int i = 1; i < arr.length; i++)
        {
            int j = i - 1;
            int key = arr[i];
            while(j >= 0 && arr[j] > key)
            {
                toolkit.ArrayUtils.swapArrayElement(arr, j, j + 1);
                j--;
            }
        }
    }
    
    public static void main(String[] args) {
        int[] arr = new int[]{3, 1, 6, 3, 5, 6, 2, 9, 1, 7};

        sort(arr);

        System.out.println(Arrays.toString(arr));
    }
}
