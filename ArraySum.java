import java.util.Scanner;

public class ArraySum{
    public static void main(String[] args){
Scanner scan = new Scanner(System.in);
int arr [] = new int [5];
for(int i = 0; i<5; i++ ){
arr[i] = scan.nextInt();
}

for(int i = 0; i<5; i++ ){
    System.out.println(arr[i]);
}

int sum = 0;
for(int i = 0 ; i<5; i++){
    sum = sum + arr[i];
}


System.out.println(sum);
    }
}