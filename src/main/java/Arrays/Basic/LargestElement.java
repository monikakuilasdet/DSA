package Arrays.Basic;

public class LargestElement {

    public static int find_Largest(int[] arr)
    {
        int largest = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>largest)
            {
                largest = arr[i];
            }
        }
        return largest;

    }

    public static void main(String[] args)
    {
        //int[] arr = {1,2,3,4,5};
        //output : 5
        int[] arr = {-1,-2,-3,-4,-5};
        //output : -1
        int largest = find_Largest(arr);
        System.out.println("Largest Element is"+largest);
        //t(c) : O(n)
        //s(c) : O(1)
    }

}
