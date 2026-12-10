/*Question 4: Count Subarrays Whose Sum Is Divisible by K
Prefix Sum + HashMap
Problem statement : Given an integer array arr and an integer k, count the number of contiguous subarrays whose sum is divisible by k.*/
package algorithm.prefixsum.PrefixSum_HashMap;

import java.util.HashMap;

public class SubArrayWhoseSumisDivisibleByK {

    public static int countSubarrays(int[] arr, int k)
    {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int sum =0;
        int count =0;
        for(int i=0;i<arr.length;i++)
        {
            sum = sum + arr[i];
            int remainder = ((sum %k)+k)% k;
            count = count + map.getOrDefault(remainder,0);
            map.put(remainder,map.getOrDefault(remainder,0)+1);

        }
        return count;
    }

    public static void main(String[] args)
    {
        int[] arr = {4, 5, 0, -2, -3, 1};
        int k =5;
        int count = countSubarrays(arr,k);
        System.out.println("Count of Array is"+count);

    }
}
