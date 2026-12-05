package algorithm.prefixsum.basicprefixsum.Basic;

public class RangeSumNegNumbers {
    public static int rangeSumNegNum(int[] arr, int L, int R)
    {
        int sum =0;
        int[] arrsum = new int[arr.length];
        for(int i=0;i<arr.length; i++)
        {
            sum = sum + arr[i];
            arrsum[i] = sum;
        }

        int rangesum = arrsum[R]-arrsum[L-1];
        return rangesum;
    }

    public static void main(String[] args)
    {
        int[] arr = {3, -2, 5, -1, 4};
        int sum =0;

        int L = 1;
        int R = 3;
        int rangesum = rangeSumNegNum(arr,L,R);
        System.out.println("sum is"+rangesum);

    }

}
