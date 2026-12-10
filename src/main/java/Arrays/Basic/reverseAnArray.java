package Arrays.Basic;

public class reverseAnArray {

    public static int[] reverse(int[] arr)
    {
        int[] arr1 = new int[arr.length];
        int j=0;
        for(int i=arr.length-1;i>=0;i--)
        {
            arr1[j] = arr[i];
            j++;
        }
        return arr1;
    }

    public static void main(String[] args)
    {
        int[] arr = {1,2,3,4,5};
        int[] arr1 = reverse(arr);
        for(int i=0;i<arr1.length; i++)
        {
            System.out.println(arr1[i]);
        }

    }
}
