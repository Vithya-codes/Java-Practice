class Program3{
    String brand;
    String model;
    int price;
    Program3(){//Default construtors- dont accept parameters
        brand = "Samsung";
        model = "Galaxy S24";
        price = 75000;
}
void display(){
   System.out.println("Brand:"+brand);
   System.out.println("Model:"+model);
    System.out.println("Price:"+price);
}
public static void main(String args[]){
    Program3 p1=new Program3();
    p1.display();
}
}