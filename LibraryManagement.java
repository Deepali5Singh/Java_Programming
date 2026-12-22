import  java.util.Scanner;

public class LibraryManagement{

    int bookID;
    String bookName;
    String Author;
    float Price;

    void details(   int bookID,
    String bookName,
    String Author,
    float Price){

        System.out.println(this.bookID = bookID);
        System.out.println(this.bookName = bookName);
        System.out.println(this.Author = Author);
        System.out.println(this.Price = Price);
        Scanner sc = new Scanner(System.in);
        float rentedAmount = sc.nextFloat();
        float finalPrice =  Price - rentedAmount;
        System.out.println(finalPrice);
    }
    public static void main(String[] args){
LibraryManagement book = new LibraryManagement();
book.details(101, "Touch of Enternity", "Sujeet Datta", 200.0f);
    }
}