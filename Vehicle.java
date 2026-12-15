class Vehicle{//single inheritance using vehicle management system
    String brand;
    String model;
    void displayDetails(){
        System.out.println("Vehiclde brand:"+brand);
        System.out.println("Vehicle model:"+model);
    }
}
class car extends Vehicle{
    int noOfdoors;
    void door(){
        displayDetails();
        System.out.println("Number of Doors:"+noOfdoors);
    }
public static void main(String args[]){
    car v=new car();
    v.brand="Toyota";
    v.model="Innova";
    v.noOfdoors=4;
    v.door();//calling methods
}
}