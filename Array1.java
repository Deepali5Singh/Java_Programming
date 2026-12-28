import java.util.Scanner;
public class Array1{
    public static void main(String[] args) {
      int a []  = new int[5];// object of arr
      for(int i =0; i<=4;i++){
        Scanner scan = new Scanner(System.in);
        a[i] = scan.nextInt();
      }
       for(int i =0; i<=4;i++){
      System.out.println(a[i]);
      }
    }
}