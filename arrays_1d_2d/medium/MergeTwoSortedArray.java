package arrays_1d_2d.medium;

import java.util.Arrays;

public class MergeTwoSortedArray {

    public static void merge(int[] arr1, int[] arr2, int m, int n)
    {
        int i = m - 1;
        int j = n - 1;
        int k = arr1.length - 1;

        while(i >= 0 && j >= 0)
        {
            if(arr1[i] < arr2[j])
            {
                arr1[k--] = arr2[j--];
            }
            else if(arr1[i] > arr2[j])
            {
                arr1[k--] = arr1[i--];
            }
            else
            {
                arr1[k--] = arr2[j--];
                arr1[k--] = arr1[i--];
            }
        }

        while(i >= 0){ arr1[k--] = arr1[i--]; }
        while(j >= 0){ arr1[k--] = arr1[j--]; }
    }
    
    public static void main(String[] args) {
        int[] arr1 = new int[]{1, 2, 3, 0, 0, 0}; // [1, 2, 3, _, _, _]
        int[] arr2 = new int[]{2, 5, 6};
        int m = 3;
        int n = 2;

        merge(arr1, arr2, m, n);

        System.out.println(Arrays.toString(arr1));
    }
}
