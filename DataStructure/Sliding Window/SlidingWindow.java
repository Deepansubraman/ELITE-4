import java.util.*;
public class SlidingWindow{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int ans=0;
        int[] arr=new int[n];
        for( int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<k;i++)
        {
            ans+=arr[i];
        }
        int max=ans;
        for(int i=k;i<n;i++)
        {
            
            ans=ans+arr[i]-arr[i-k];
            max= Math.max(ans,max);
            
        }
        System.out.println(max);
    }
}