import java.util.*;
public class TwoSum {
    public static void main(String[] args)
    {
        List<List<Integer>>arr1=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int target=sc.nextInt();
        int right=n-1;
        int left=0;
        int count=0;
        while(right>left)
        {
            int sum=arr[right]+arr[left];
            if(sum==target)
            {
                
                arr1.add(new ArrayList<>());
                arr1.get(count).add(arr[left]);
                arr1.get(count).add(arr[right]);
                left++;
                right--;
                count++;
            }
            else if(sum>target)
            {
                right--;
            }
            else
            {
                left++;
            }
        }
        if(count==0)
        {
            System.out.println("False");
            return;
        }
        else
        {
            for(int i=0;i<count;i++)
            {
                System.out.println(arr1.get(i).get(0)+","+arr1.get(i).get(1));
            }
        }
    }
}
