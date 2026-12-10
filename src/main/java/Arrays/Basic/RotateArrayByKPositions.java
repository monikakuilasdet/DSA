package Arrays.Basic;

public class RotateArrayByKPositions {
    public static int[] rotateArrayByKPos(int[] arr , int k)
    {
        int[] temp = new int[k];
        for(int i=0;i<k;i++)
        {
            temp[i] = arr[i];
        }
        for(int i=k;i<arr.length;i++)

        {
            arr[i-k] = arr[i];
        }
        for(int i= arr.length-k;i<arr.length;i++)
        {
            arr[i] = temp[i+k-arr.length];
        }
        return arr;
    }
    public static void main(String[] args)
    {
        int[] arr = {1,2,3,4,6,7,9};
        int k = 3;
        int[] arr1 = rotateArrayByKPos(arr,k);
        for(int i=0;i<arr1.length;i++)
        {
            System.out.println(arr1[i]);
        }
    }
}
