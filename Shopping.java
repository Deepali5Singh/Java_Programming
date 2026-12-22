public class Shopping{

    void cart(String product1, String product2){
          System.out.println(product1);
            System.out.println(product2);
    }

    void cart(float price1, float price2){
          System.out.println(price1);
            System.out.println(price2);
            double total = price1 + price2;
              System.out.println(total);
    }
 public static void main(String[] args){
        Shopping bill = new Shopping();
        bill.cart("Cake", "pudding");
        bill.cart(100.0f, 200.20f);
    }
}