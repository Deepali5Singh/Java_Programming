import java.util.Scanner;
public class find2Array{
    public static void main(String[] args) {
int arr [] [] = {{1,2,3}, {3,7,5}, {8,5,6}};
Scanner scan = new Scanner(System.in);
int target = scan.nextInt();
for(int i = 0; i<3; i++){
for(int j = 0; j<3; j++){
 if(arr [i] [j] == target){
    System.out.print("The row is " + i + "The column is " + j);
    break;
 }
}
}
    }
}