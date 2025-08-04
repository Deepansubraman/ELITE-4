import java.util.*;
public class widowWithAll {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int ans=0;
        for(int i=0;i<k;i++)
        {
            ans+=arr[i];
        }
        if(n==k)
        {
            System.out.println("True");
            return;
        }
        for(int i=k;i<n;i++)
        {
            ans+=arr[i]-arr[i-k];
            if(ans==k)
            {
                System.out.println("True");
                return;
            }
        }
        System.out.println("False");
        
    }
}