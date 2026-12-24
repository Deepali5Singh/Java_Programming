import java.util.ArrayList;
public class Operation2{
    public static void main(String[] args){
ArrayList <Integer> list = new ArrayList<Integer> ();

list.add(0,1);
list.add(1,3);
list.add(2,5);
list.add(3,7);
// print the array list 
System.out.println(list);

// remove element from arrayList

list.remove(3);// pass index number
System.out.println(list);
    }
}