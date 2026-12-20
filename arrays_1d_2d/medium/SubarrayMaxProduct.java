package arrays_1d_2d.medium;

public class SubarrayMaxProduct {

    public static int findMax(int[] arr)
    {
        int max = Integer.MIN_VALUE;
        int currMax = arr[0];
        int currMin = arr[0];

        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] < 0)
            {
                int temp = currMax;
                currMax = currMin;
                currMin = temp;
            }

            currMax = Math.max(arr[i] ,currMax * arr[i]);

            currMin = Math.min(arr[i], currMin * arr[i]); 

            max = Math.max(max, currMax);

        }

        return Math.max(max, arr[0]);
    }
    
    public static void main(String[] args) {
        
        int[] arr = new int[]{2, 3, -2, 4, -5};

        System.out.println(findMax(arr));
    }
}
