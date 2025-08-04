package DataStructure.Sorting;
import java.util.*;
public class BubbleSort {
    public static void main(String[] args) {
        int[] arr={5, 1, 4, 2, 8};
        for(int i=0;i<arr.length-1;i++)
        {
            boolean s=false;
            for(int j=0;j<arr.length-i-1 ;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    s=true;
                }
            }
            if(!s)
            {
                break;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
