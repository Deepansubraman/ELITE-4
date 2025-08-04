import java.util.*;
public class MaximumAverageSubArray {

    public static void main(String[] args)
    {
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int arr[]=new int[n];
            for(int i=0;i<n;i++)
            {
                arr[i]=sc.nextInt();
            }
            int k=sc.nextInt();
            int left=0;
            int right=0;
            double max=Double.NEGATIVE_INFINITY;
            double sum=0;
            while(right<n)
            {
                
                if(right-left+1>k)
                {
                   sum=sum+arr[right]-arr[left];
                   left++;
                   right++;
                }
                else{
                    sum=sum+arr[right];
                    right++;
                }
                
                double avg=sum/4.0;
                max=Math.max(avg,max);
            }
            System.out.println(max);

    }
}