package ExceptionHandling;
import java.util.*;

class InvalidAgeException extends Exception{
    public InvalidAgeException(String a)
    {
        super(a);
    }
}
public class CustomError {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try{
            int f=sc.nextInt();
            if(f<18)
            {
                throw new InvalidAgeException("you are not eligible to vote");
            }
            System.out.println("You are eligible to Vote");
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
