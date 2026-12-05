package algorithm.prefixsum.basicprefixsum.Basic;

public class MultipleRangeQueries
{

public static int[] prefix_range_sum(int[] arr, int[][] queries)
{
    int[] arrsum = new int[arr.length];
    int[] result = new int[queries.length];
    int sum =0;

    //calculate prefixsum of array
    for(int i=0;i<arr.length;i++)
    {
        sum = sum + arr[i];
        arrsum[i] = sum;
    }

    //Check range and generate prefixsum
    for(int j=0;j<queries.length;j++)
    {
        //check left and right
        int left = queries[j][0];
        int right = queries[j][1];
        if(left ==0)
        {
            int prefixsum = arrsum[right];
            result[j] = prefixsum;
        }
        else {
            int prefixsum = arrsum[right]-arrsum[left-1];
            result[j] = prefixsum;
        }

    }
    return result;
}


    public static void main(String[] args)
    {
        int[] arr = {1,2,3,4,5};
        int[][] queries = {{0,2},{1,3}};
        int[] result = prefix_range_sum(arr, queries);
        for(int i=0;i<result.length; i++)
        {
            System.out.println("Result is"+result[i]);
        }

}
}
