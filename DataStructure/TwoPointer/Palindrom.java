import java.util.*;
public class Palindrom
{
public static void main(String[] args)
{
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    int right=s.length()-1;
    int left=0;
    while(left<right)
    {
        if(s.charAt(left)!=s.charAt(right))
        {
            System.out.println("False");
            return;
        }
        right--;
        left++;
    }
    System.out.println("True");
}
}