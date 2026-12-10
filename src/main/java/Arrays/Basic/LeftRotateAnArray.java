package Arrays.Basic;

public class LeftRotateAnArray {

    public static int[] leftRotateAnArrayByOnePlace(int[] arr)
    {
        int left = arr[0];
        for(int i=1;i<arr.length;i++)
        {
             arr[i-1]=arr[i];
        }
        arr[arr.length-1] = left;
         return arr;
    }

    public static void main(String[] args)
    {
        int[] arr = {1,2,3,4};
        int[] arr1 = leftRotateAnArrayByOnePlace(arr);
        for(int i=0;i<arr1.length;i++)
        {
            System.out.println(arr1[i]);
        }

    }
}
