public class Billing{

    void display(String productName) {
System.out.println(productName);
    }

        void display(float  Price, int quantity) {
System.out.println(Price);
System.out.println("Total : " + Price * quantity );
    }

    

     public static void main(String[] args){
        Billing bill = new Billing();
        bill.display("Oats");
        bill.display(522.0f, 2);
    }
}