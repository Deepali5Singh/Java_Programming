import java.util.Scanner;
public class CarShowRoom{
    String brand;
    String model;
    float price;
    int year;
    void details(String brand,String model,float price,int year){
System.out.println(this.brand = brand);
System.out.println(this.model = model);
System.out.println(this.price = price);
System.out.println(this.year = year);
Scanner sc = new Scanner(System.in);
int discountRate = sc.nextInt();
float finalPrice = price - discountRate;
System.err.println(finalPrice);

    }

    public static void main(String[] args) {
      CarShowRoom car = new CarShowRoom();
      car.details("BMW", "Ferrari", 450000.0f, 2006);  
    }
}