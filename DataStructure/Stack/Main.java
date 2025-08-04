package DataStructure.Stack;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Stack<String> st=new Stack<>();
        st.push("Apple");
        st.push("Banana");
        st.push("Cherry");
        st.push("Date");
        

        System.out.println("Stack: " + st);
        System.out.println("Top element: " + st.peek());
        System.out.println("Popped element: " + st.pop());



    }
}
