package Arrays.Basic;

import java.util.ArrayList;

public class RemoveDuplicatesFromSortedArray {
    public static ArrayList<Integer> removeDuplicate(int[] arr)
    {
        ArrayList<Integer> result = new ArrayList<>();
        result.add(arr[0]);
      for(int i=1;i<arr.length;i++)
      {
          if(arr[i]!=arr[i-1])
          {
              result.add(arr[i]);
          }
      }
      return result;
    }
    public static void main(String[] args)
    {
        int[] arr = {1,1,2,2,3};
        ArrayList<Integer> result = new ArrayList<>();
        result = removeDuplicate(arr);
        for(int i=0;i<result.size();i++)
        {
            System.out.print(result.get(i));
        }

    }
}
