public class MobileManagement{


    void details (String MobileName, String RAM){
System.out.println(MobileName);
System.out.println(RAM);
    }

    void details (float price, int year){
        System.out.println(price);
        System.out.println(year);
    }
    public static void main(String[] args){
        MobileManagement mobile =  new MobileManagement();
mobile.details("Samsung Galaxy Note 7", "32GB");
mobile.details(45000.0f, 2006);
    }
}