import java.util.Scanner;
public class Reverse3{
    public static void main(String[] args){
        Scanner scan =  new Scanner(System.in);
        int arr []= new int [5];
        int rev []= new int [5];
        int j = rev.length-1;
        System.out.println("Enter the array elements");
        for(int i = 0; i< arr.length-1; i++){
         arr[i] = scan.nextInt();
        }
        System.out.println("The array elements are");
        for(int i = 0; i< arr.length-1; i++){
         System.out.println(arr[i]);
        }
    }
}