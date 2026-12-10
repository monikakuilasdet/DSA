package algorithm.prefixsum.basicprefixsum.Basic;

public class PrefixAverage {

    public static int[] prefixavg (int[] arr)
    {
        int sum =0;
        int[] result = new int[arr.length];
        for(int i =0; i<arr.length; i++)
        {
            sum = sum + arr[i];
            int avg = sum / (i+1);
            result[i] = avg;
        }
        return result;
    }

    public static void main(String[] args)
    {
        int[] arr = {2,4,6};
        //output = {2,3,4};
        int[] result = prefixavg(arr);
        for(int i=0;i<result.length; i++)
        {
            System.out.println("Average is"+result[i]);
        }
    }
}
