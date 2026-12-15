abstract class Payment{
    double amount;
    abstract void processPayment();
    void displayAmount(){
        System.out.println("Amount:"+amount);
    }
}
class UPIPayment extends Payment{
    void processPayment(){
        System.out.println("Payment through UPI");
    }
}
class CardPayment extends Payment{
    void processPayment(){
        System.out.println("Payment through Card");
    }
}
class Program16{
    public static void main(String args[]){
        UPIPayment upi=new UPIPayment();
        upi.amount=500;
        upi.displayAmount();
        upi.processPayment();
        CardPayment card=new CardPayment();
        card.amount=1000;
        card.displayAmount();
        card.processPayment();
    }
}