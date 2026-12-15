//Hierachical inheritance - multiple children have one parent class
class BankAccount{//Bank Management System
    String accountHolder;
    int accountNumber;
    void displayAccount(){
        System.out.println("Name:"+accountHolder);
        System.out.println("Account Number:"+accountNumber);
    }
}
class SavingsAccount extends BankAccount{
    double interestRate;
    void displaySavings(){
        displayAccount();
        System.out.println("Interest rate:"+interestRate);
    }
}
class CurrentAccount extends BankAccount{
    int overdraftLimit;
    void displayCurrent(){
        displayAccount();
        System.out.println("Overdrafe Limit:"+overdraftLimit);
    }
}
class Main1{
public static void main(String args[]){
    SavingsAccount s=new SavingsAccount();
    s.accountHolder="Priya";
    s.accountNumber=101;
    s.interestRate=4.5;
    CurrentAccount c=new CurrentAccount();
    c.accountHolder="Arun";
    c.accountNumber=102;
    c.overdraftLimit=50000;
    s.displaySavings();
    c.displayCurrent();
}
}
