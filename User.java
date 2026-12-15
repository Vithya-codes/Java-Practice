class User{//Online shopping system
    String username;
    String email;
    void displayUserdetails(){
        System.out.println("User name:"+username);
        System.out.println("Email:"+email);
    }
}
class Customer extends User{
    int customerId;
    double purchaseAmount;
    void displayCustomerdetails(){
        System.out.println("Customer Id:"+customerId);
        System.out.println("Purchase Amount:"+purchaseAmount);
    }
}
class Order extends Customer{
    int deliveryCharge;
    void displayCharge(){
        displayUserdetails();
        displayCustomerdetails();
        double finalBill=purchaseAmount+deliveryCharge;
        System.out.println("Delivery charge:"+deliveryCharge);
        System.out.println("Final bill:"+finalBill);
    }
public static void main(String args[]){
    Order o=new Order();
    o.username="Priya";
    o.email="priya@gmail.com";
    o.customerId=201;
    o.purchaseAmount=2000;
    o.deliveryCharge=100;
    o.displayCharge();
}
}