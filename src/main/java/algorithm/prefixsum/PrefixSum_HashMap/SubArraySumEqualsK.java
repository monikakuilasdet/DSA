package algorithm.prefixsum.PrefixSum_HashMap;

import java.util.HashMap;

public class SubArraySumEqualsK {

    public static int count_subarrays(int[] arr, int k)
    {
        int sum =0,  count=0;
        HashMap<Integer,Integer> map = new HashMap<>();
        // Prefix sum 0 has occurred once before the array
        map.put(0,1);

        for(int i=0;i<arr.length;i++)
        {
           sum = sum + arr[i];
            // Add the frequency of the required previous prefix sum
           count += map.getOrDefault(sum-k,0);

            // Store or update the frequency of current prefix sum
           map.put(sum,map.getOrDefault(sum,0)+1);
        }

        return count;
    }

    public static void main(String[] args)
    {
        int[] arr = {1,1,1};
        int k=2;
        //output : 2
        int count = count_subarrays(arr,k);
        System.out.println("Subarrays is"+count);
    }
}
