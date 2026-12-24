import java.util.ArrayList;
import java.util.Collections;
public class Operation {
    public static void main(String[] args) {
    ArrayList <Integer> list = new ArrayList <Integer> ();
    // we can directly insert element in arraylist
    list.add(9);
    list.add(1);
    list.add(5);
    list.add(8);
    list.add(7);
    list.add(3);
    System.out.println(list);
    Collections.sort(list);
    System.out.println(list);

    }
}