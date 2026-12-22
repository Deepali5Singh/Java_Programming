public class BankAccount1{
  static String AccHolder;
static float avaialableamount = 20000;
  void deposit( float cashDeposit ) {
if (cashDeposit >0 ){
    avaialableamount = cashDeposit + avaialableamount;
}

System.out.println(avaialableamount);
    }
    
void withdraw (float withdrawAmmount){
if(withdrawAmmount> avaialableamount){
    System.out.println("The available amount is not sufficient");
}

else {
    float cashWithdraw = avaialableamount - withdrawAmmount;
    System.out.println(cashWithdraw);

}

}


    
public static void main(String[] args){
  BankAccount1 acc = new BankAccount1();
    System.err.println(acc.AccHolder = "Nisha");
  acc.deposit(1000000.0f);
  acc.withdraw(500000.0f);

}
}