package arrays_1d_2d.hard;

public class CountInversions {

    static int counts;

    public static void alteredMerge(int[] arr, int low, int mid, int high)
    {
        int i = low;
        int j = mid + 1;

        while(i <= mid && j <= high)
        {
            if(arr[i] > arr[j])
            {
                j++;
            }
            else
            {
                counts += (j - (mid + 1));
                i++;
            }
        }

        while(i <= mid)
        {
            counts += (j - (mid + 1));
            i++;
        }


        i = low;
        j = mid + 1;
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

    public static void mergeSort(int[] arr, int low, int high)
    {
        if(low >= high) return;

        int mid = low + (high - low) / 2;

        mergeSort(arr, low, mid);
        mergeSort(arr, mid + 1, high);
        alteredMerge(arr, low, mid, high);
    }
    
    public static void count(int[] arr)
    {
        mergeSort(arr, 0, arr.length - 1);
    }

    public static void main(String[] args) {
        
        int[] arr = new int[]{2, 3, 7, 1, 3, 5};

        count(arr);

        System.out.println(counts);
    }
}
