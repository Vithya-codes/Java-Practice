class Program5{//Construtor Overloading
    String brand;
    int price;
    Program5(){//Constructor 1:with no arguments
        brand="Unknown";
        price=0;
    }
    Program5(String brand){//Constructor 2:with one argument
        this.brand=brand;
        price=15000;
    }
    Program5(String brand,int price){//Constructor 3:with two arguments
        this.brand=brand;
        this.price=price;
    }
void display(){
    System.out.println("Brand:"+brand);
    System.out.println("Price:"+price);
}
public static void main(String args[]){
    Program5 p1=new Program5();
    Program5 p2=new Program5("Samsung");
    Program5 p3=new Program5("Apple",80000);
    p1.display();
    p2.display();
    p3.display();
}
}