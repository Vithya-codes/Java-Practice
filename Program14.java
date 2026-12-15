//Abstraction
abstract class Shape{
    abstract void calculateArea();
        void display(){
            System.out.println("Calculating Area");
        }
}
class Circle extends Shape{
    void calculateArea(){
        System.out.println("Area of Circle: 78.5");
    }
}
class Program14{
    public static void main(String args[]){
        Circle c=new Circle();
        c.display();
        c.calculateArea();
    }
}