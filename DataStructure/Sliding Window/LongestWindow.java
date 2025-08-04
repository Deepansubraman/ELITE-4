import java.util.*;
public class LongestWindow {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int left=0;
        int right=0;
        int max=0;
        int sum=0;
        int zero=0;
        while(right<n)
        {
           if(arr[right]==0)
           {
                zero++;
           }
           while(zero>1)
           {
            if(arr[left]==0)
            {
                zero--;
            }
            left++;
           }
             max=Math.max(max,right-left+1);
             right++;
    }
    System.out.println(max);
}
}

