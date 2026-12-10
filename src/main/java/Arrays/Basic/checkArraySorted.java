package Arrays.Basic;

public class checkArraySorted {

    public static boolean isArraySorted(int[] arr)
    { boolean isSorted = true;
        for(int i=1;i<arr.length;i++)
        {
            if(arr[i-1]>arr[i])
            {
                isSorted = false;
                break;
            }
        }
        return isSorted;
    }

    public static void main(String[] args)
    {
        int[] arr = {1,2,2,4};
        boolean isSorted = isArraySorted(arr);
        System.out.println("Array is"+isSorted);
    }
}
