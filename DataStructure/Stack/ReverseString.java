package DataStructure.Stack;
import java.util.*;
public class ReverseString {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    String str=sc.nextLine();
    Stack<Character> st = new Stack<>();
    for(char ch:str.toCharArray())
    {
        st.push(ch);
    }
    while(!st.isEmpty())
    {
        System.out.print(st.pop());
    }
}

}