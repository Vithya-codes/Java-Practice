class Program7{//encapsulation
    private String accountHolder;
    private double balance;
    public void setHolder(String accountHolder){
        this.accountHolder=accountHolder;
    }
    public void setBalance(double balance){
        if(balance>=1000){
        this.balance=balance;
        }
    }
    public String getHolder(){
        return accountHolder;
    }
    public double getBalance(){
        return balance;
    }
public static void main(String args[]){
    Program7 p1=new Program7();
    p1.setHolder("Anu");
    p1.setBalance(5000);
    System.out.println("Account Holder:"+p1.getHolder());
    System.out.println("Balance:"+p1.getBalance());
}
}