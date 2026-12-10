package Arrays.Basic;

public class SecondSmallestElement {

    public static int second_smallest_element(int[] arr)
    {
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]<smallest)
            {
                smallest = arr[i];
            }
            if(arr[i]>smallest && arr[i]<secondSmallest)
            {
                secondSmallest = arr[i];
            }
        }
        return secondSmallest;

    }

    public static void main(String[] args)
    {
        int[] arr = {12,35,1,10,34};
        int second_smallest_element = second_smallest_element(arr);
        System.out.println("Second smallest element is"+second_smallest_element);
    }
}
