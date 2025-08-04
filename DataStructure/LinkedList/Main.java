package DataStructure.LinkedList;
import java.util.*;
public class Main {
    public static void main(String[] args)
    {
        LinkedList<String>  List=new LinkedList<>();
        List.add("Apple");
        List.add("Banana");
        List.add("Cherry");
        List.add("Date");
        List.add("Elderberry");
        List.add("Fig");



        System.out.println(List.getFirst());
        System.out.println(List.getLast());
    }
}
