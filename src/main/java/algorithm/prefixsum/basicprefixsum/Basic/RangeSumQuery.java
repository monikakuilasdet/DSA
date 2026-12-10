package algorithm.prefixsum.basicprefixsum.Basic;

public class RangeSumQuery {

    public static int rangeQuery(int[] arr, int L, int R)
    {
        int[] arrsum = new int[arr.length];
        int sum=0, sumRange =0;
        //Get the sum of arr:
        for(int i=0; i< arr.length; i++)
        {
            sum = sum + arr[i];
            arrsum[i] = sum;
        }
        //To get range sum:

            sumRange = arrsum[R] - arrsum[L-1];


        return sumRange;
    }

    public static void main(String[] args)
    {
//        int[] arr = {2,4,1,5,3};
        int[] arr = {2,4,1,5,3};
        int L=1, R=3;
        int sumRange = rangeQuery(arr,L,R);
        System.out.println("Sum is"+sumRange);


    }
}
