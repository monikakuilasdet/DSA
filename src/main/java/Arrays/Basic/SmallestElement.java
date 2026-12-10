package Arrays.Basic;

public class SmallestElement {
    public static int find_smallest(int[] arr)
    {
        int smallest = Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]<smallest)
            {
                smallest = arr[i];
            }
        }
        return smallest;
    }
    public static void main(String[] args)
    {
        int[] arr = {3,9,2,7};
        int smallest = find_smallest(arr);
        System.out.println("Smallest element is"+smallest);

    }
}
