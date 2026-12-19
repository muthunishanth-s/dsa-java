package sorting.advanced;

import java.util.Arrays;

public class QuickSort {

    public static int partition(int[] arr, int low, int high)
    {
        int i = low - 1;
        int pivot = arr[high];

        for(int j = low; j < high; j++)
        {
            if(arr[j] < pivot)
            {
                toolkit.ArrayUtils.swapArrayElement(arr, j, i + 1);
                i++;
            }
        }

        toolkit.ArrayUtils.swapArrayElement(arr, i + 1, high);

        return i + 1;
    }

    public static void quickSort(int[] arr, int low, int high)
    {
        if(low >= high) return;

        int pi = partition(arr, low, high);
        quickSort(arr, low, pi - 1);
        quickSort(arr, pi + 1, high);
    }
    
    public static void main(String[] args) {
        int[] arr = new int[]{3, 1, 6, 3, 5, 6, 2, 9, 1, 7};

        quickSort(arr, 0, arr.length - 1);

        System.out.println(Arrays.toString(arr));
    }
}
