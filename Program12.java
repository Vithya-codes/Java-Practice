class Bank{
    void displayInterest(){
        System.out.println("Principal amount is 5%");
    }
}
class SBI extends Bank{
    void displayInterest(){
        System.out.println("SBI Interest rate:7%");
    }
}
public class Program12{
    public static void main(String args[]){
        SBI s=new SBI();
        s.displayInterest();
    }
}