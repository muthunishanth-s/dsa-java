package sorting.advanced;

import java.util.Arrays;

public class MergeSort {

    public static void sort(int[] arr, int low, int mid, int high)
    {
        int i = low;
        int j = mid + 1;
        int k = 0;
        int[] temp = new int[high - low + 1];

        while(i <= mid && j <= high) 
        {
            if(arr[i] <= arr[j])
            {
                temp[k++] = arr[i++];
            }
            else
            {
                temp[k++] = arr[j++];
            }
        }

        while(i <= mid){ temp[k++] = arr[i++]; }
        while(j <= high){ temp[k++] = arr[j++]; }

        k = low;
        for(int x = 0; x < temp.length; x++)
        {
            arr[k++] = temp[x];
        }
    }

    public static void mergesort(int[] arr, int low, int high)
    {
        if(low >= high) return;

        int mid = low + (high - low) / 2;

        mergesort(arr, low, mid);
        mergesort(arr, mid + 1, high);
        sort(arr, low, mid, high);
    }

    public static void main(String[] args) {
        int[] arr = new int[]{3, 1, 6, 3, 5, 6, 2, 9, 1, 7};

        mergesort(arr, 0, arr.length - 1);

        System.out.println(Arrays.toString(arr));
    }
}
