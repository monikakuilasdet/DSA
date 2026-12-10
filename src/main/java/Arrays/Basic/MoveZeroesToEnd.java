package Arrays.Basic;

public class MoveZeroesToEnd
{
    public static int[] moveZerosToEnd(int[] arr)
    {
        int count=0;
        for(int i=0;i<arr.length;i++)
            {
                if (arr[i] != 0) {
                    int temp = arr[i];
                    arr[i] = arr[count];
                    arr[count] = temp;
                    count++;
                }
            }
        return arr;
        }

        public static void main (String[]args)
        {
            int[] arr = {0, 1, 0, 3, 12};
            int[] arr1 = moveZerosToEnd(arr);
            for (int i = 0; i < arr1.length; i++) {
                System.out.print(arr[i]);
            }
        }
    }

