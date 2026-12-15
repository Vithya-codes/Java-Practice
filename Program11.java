//Polymorphism - Method Overriding
class Program1{
    void start(){
        System.out.println("Vehicle is starting");
    }
}
class Car extends Program1{
    void start(){
        System.out.println("Car starts with a button");
    }
}

public class Program11{
public static void main(String args[]){
    Car c = new Car();
    c.start();
}
}
