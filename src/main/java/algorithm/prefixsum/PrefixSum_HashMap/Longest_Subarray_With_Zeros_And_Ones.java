package algorithm.prefixsum.PrefixSum_HashMap;

import java.util.HashMap;

public class Longest_Subarray_With_Zeros_And_Ones {

    public static int  longestSubArray(int[] arr)
    {

        HashMap<Integer,Integer> map = new HashMap<>();
        int sum =0;
        int maxLength =0;
        map.put(0,-1);
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i] ==0)
            {
               sum +=-1;
            }
            else
            {
                sum+=1;
            }
            if(map.containsKey(sum))
            {
                int length = i-map.get(sum);
                maxLength = Math.max(length,maxLength);
            }
            else {
                map.put(sum,i);
            }
        }

        return maxLength;

    }

    public static void main(String[] args)
    {
        int[] arr = {0,1,0,1,1,1,0};
        int maxLength = longestSubArray(arr);
        System.out.println("Maxlength is"+maxLength);

    }
}
