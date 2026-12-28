import java.util.ArrayList;
public class Operation1{

    public static void main(String[] args) {
ArrayList <Integer> list = new ArrayList <Integer> ();

list.add(0,2);
list.add(1,6);
list.add(2,4);
list.add(3,8);

//Print the array list 

System.out.println(list);
// update the element present in the index of array List
list.set(2, 10);
System.out.println(list);
    }
}