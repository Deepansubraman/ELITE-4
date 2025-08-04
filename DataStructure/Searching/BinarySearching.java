import java.util.*;
public class BinarySearching {
    
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of elements in the array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array in sorted order:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the element to search:");
        int target = sc.nextInt();
        int r=arr.length-1;
        int l=0;
        while(r>=l)
        {
            int mid=r+(r-l)/2;
            if(arr[mid]==target)
            {
                System.out.println(mid+1);
                return;
            }
            else if(arr[mid]<target)
            {
                l=mid+1;
            }
            else
            {
                r=mid-1;
            }
        }
        System.out.println("-1"); 
    }
}
