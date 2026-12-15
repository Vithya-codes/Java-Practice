class Vehicle{//Vehicle Management System using hierarchical inheritance.
    String brand;
    double price;
    void displayVehicle(){
        System.out.println("Brand:"+brand);
        System.out.println("Price:"+price);
    }
}
class Car extends Vehicle{
    int seatingCapacity;
    void displayCar(){
        displayVehicle();
        System.out.println("Seating Capacity:"+seatingCapacity);
    }
}
class Bike extends Vehicle{
    int helmetRequired;
    void displayBike(){
        displayVehicle();
        System.out.println("Helmet required:"+helmetRequired);
    }
}
class Transport{
    public static void main(String[] args){
        Car c=new Car();
        c.brand="Toyota";
        c.price=1500000;
        c.seatingCapacity=6;
        Bike b=new Bike();
        b.brand="Tata";
        b.price=60000;
        b.helmetRequired=3;
        c.displayCar();
        b.displayBike();
    }
}