package algorithm.prefixsum.basicprefixsum.Basic;

public class BasicPrefixSum {
    public static int[] basicPrefixSum(int[] arr)
    {
        int sum =0;
        int[] arrsum = new int[arr.length];
        for(int i=0; i<arr.length; i++)
        {
            sum = sum + arr[i];
            arrsum[i] = sum;

        }
        return arrsum;
    }
    public static void main(String[] args)
    {
        int[] arr = {2,4,1,5};
        int[] arrsum = basicPrefixSum(arr);
        for(int i=0;i<arrsum.length;i++)
        {
            System.out.println(arrsum[i]);
        }

    }

    //Output:
//    2 6 7 12
    }
