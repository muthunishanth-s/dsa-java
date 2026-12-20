package arrays_1d_2d.medium;

public class MajorityElementTwo {

    public static int majority(int[] arr)
    {
        int n = arr.length;

        int maj1 = -1; 
        int maj2 = -1;
        int count1 = 0;
        int count2 = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == maj1)
            {
                count1++;
            }
            else if(arr[i] == maj2)
            {
                count2++;
            }
            else if(count1 == 0)
            {
                maj1 = arr[i];
                count1 = 1;
            }
            else if(count2 == 0)
            {
                maj2 = arr[i];
                count2 = 1;
            }
            else
            {
                count1--;
                count2--;
            }
        }
        
        // Check
        count1 = 0;
        count2 = 0;
        for (int i = 0; i < arr.length; i++) 
        {
            if(maj1 == arr[i]) count1++;
            else if(maj2 == arr[i]) count2++;
        }

        return count1 > n / 3 ? maj1 : count2 > n / 3 ? maj2 : -1;
    }
    public static void main(String[] args) {

        int[] arr = new int[]{1, 2, 1, 1, 2, 4, 5};

        System.out.println(majority(arr));
    }
}
