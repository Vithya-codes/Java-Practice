class Program6{// Encapsulation
    private String customerName;//Hiding neccessary details
    private double balance;
    public void setName(String customerName){//setter method
        this.customerName=customerName;
    }
    public void setBalance(double balance){
        if(balance>=0){
        this.balance=balance;
        }
    }
    public String getName(){//getter methods
        return customerName;
    }
    public double getBalance(){
        return balance;
    }
public static void main(String args[]){
    Program6 p1=new Program6();
    p1.setName("Anu");//modify the value
    System.out.println("Name:"+p1.getName());//retrieve the value
    p1.setBalance(50000);
    System.out.println("Balance:"+p1.getBalance());
}
}