package Arrays.Basic;

public class SecondLargestElement {

    public static int find_second_largest(int[] arr)
    {
        int largest = Integer.MIN_VALUE;
        int second_largest = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>largest)
            {
                largest = arr[i];
            }
            if(arr[i]>second_largest && arr[i]<largest)
            {
                second_largest = arr[i];
            }
        }

        return second_largest;
    }

    public static void main(String[] args)
    {
        int[] arr = {12,35,1,10,34};
        int second_largest = find_second_largest(arr);
        System.out.println("Second largest is"+second_largest);

    }

    //T(C) : O(N)
    //S(C) :O(1)
}
