package algorithm.prefixsum.PrefixSum_HashMap;

import java.util.HashMap;

public class LongestSubarrayWithSumK {

    public static int longestSubarray(int[] arr, int k)
    {
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum =0;
        int maxcount=0;
        //we need sum and index, hence storing sum as 0 at index -1
        map.put(0,-1);
        for(int i=0;i<arr.length;i++)
        {
            sum+=arr[i];
            if(map.containsKey(sum-k))
            {
                int length = i- map.get(sum-k);
                maxcount = Math.max(maxcount, length);
            }

            //we only want to store first ccount to get longest subarray
            if(!map.containsKey(sum))
            {
                map.put(sum,i);
            }
        }
       return maxcount;


    }
    

    public static void main(String[] args)
    {
        int[] arr = {1, 2, 3, -2, 2, 1};
        int k=5;
        int maxcount = longestSubarray(arr,k);

        System.out.println("Maxcount is"+maxcount);

    }
}
