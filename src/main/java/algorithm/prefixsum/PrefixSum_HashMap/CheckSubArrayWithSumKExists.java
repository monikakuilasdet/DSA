package algorithm.prefixsum.PrefixSum_HashMap;

import java.util.HashMap;

public class CheckSubArrayWithSumKExists {
    public static boolean checkSubArrayWithSumExists(int[] arr, int k) {
        int sum = 0;
        // Store previously seen prefix sums
        HashMap<Integer, Integer> prefixSum = new HashMap<>();

        // Important: handles subarrays starting at index 0
        prefixSum.put(0, -1);

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];

            //check if previous sum exists
            if (prefixSum.containsKey(sum - k)) {
                return true;
            }
            // Store current prefix sum
            prefixSum.put(sum, i);

        }
        return false;
    }


    public static void main(String[] args)
    {
        int[] arr = {1,2,3,4};
        int k=7;
        boolean found = checkSubArrayWithSumExists(arr,k);
        System.out.println("Found status"+found);
    }
}

/*Give a two liner time and space complexity
Time Complexity: O(n) — Traverse the array once; HashMap lookup and insertion are O(1) average.

Space Complexity: O(n) — HashMap stores up to n distinct prefix sums.*/
