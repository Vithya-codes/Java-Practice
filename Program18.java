interface Bank{
    void deposit();
}
interface Loan{
    void applyLoan();
}
class Customer implements Bank,Loan{
    public void deposit(){
        System.out.println("Amount deposited");
    }
    public void applyLoan(){
        System.out.println("Loan applied");
    }  
}
public class Program18{
    public static void main(String args[]){
        Customer c= new Customer();
        c.deposit();
        c.applyLoan();
    }
}