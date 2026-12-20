package arrays_1d_2d.hard;

public class ReversePairs {
    
    static int count = 0;

    public static void reversePairs(int[] nums) {
        
        mergeSort(nums, 0, nums.length - 1);

    }

    public static void mergeSort(int[] nums, int low, int high)
    {
        if(low >= high) return;

        int mid = low + (high - low) / 2;

        mergeSort(nums, low, mid);
        mergeSort(nums, mid + 1, high);
        alteredMergeSort(nums, low, mid, high);
    }

    public static void alteredMergeSort(int[] nums, int low, int mid, int high)
    {

        int i = low;
        int j = mid + 1;
        
        while(i <= mid && j <= high)
        {
            if((long) nums[i] > 2L * nums[j])
            {
                j++;
            }
            else
            {
                count += (j - (mid + 1));
                i++;
            }
        }

        while(i <= mid)
        {
            count += (j - (mid + 1));
            i++;
        }
        

        i = low;
        j = mid + 1;
        int k = 0;
        int[] temp = new int[high - low + 1];

        while(i <= mid && j <= high)
        {
            if(nums[i] <= nums[j])
            {
                temp[k++] = nums[i++];
            }
            else
            {
                temp[k++] = nums[j++];
            }
        }

        while(i <= mid){ temp[k++] = nums[i++]; }
        while(j <= high){ temp[k++] = nums[j++]; }

        k = low;
        for(int x = 0; x < temp.length; x++)
        {
            nums[k++] = temp[x];
        }
    }

    public static void main(String[] args) {
        
        int[] arr = new int[]{1,3,2,3,1};

        reversePairs(arr);

        System.out.println(count);
    }
}
