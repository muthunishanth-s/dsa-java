package arrays_1d_2d.medium;

public class SubarrayMaxProduct {

    public static int findMax(int[] arr)
    {
        int size = arr.length;
        int prefix = 1;
        int suffix = 1;
        int max = Integer.MIN_VALUE;

        for(int i = 0, j = size - 1; i < size && j >=0; i++, j--)
        {
            if(arr[i] == 0) prefix = 1;
            if(arr[j] == 0) suffix = 1;

            prefix *= arr[i];

            max = Math.max(max, prefix);

            suffix *= arr[j];

            max = Math.max(max, suffix);
        }

        return max;

    }
    
    public static void main(String[] args) {
        
        int[] arr = new int[]{2, 3, -2, 4, -5};

        System.out.println(findMax(arr));
    }
}
