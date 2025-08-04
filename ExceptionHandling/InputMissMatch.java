package ExceptionHandling;
import java.util.*;
public class InputMissMatch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        try{
            int a=sc.nextInt();
            if(a<18)

            {
                throw new InputMismatchException("Age not found");
            }
            
        }
        
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}
