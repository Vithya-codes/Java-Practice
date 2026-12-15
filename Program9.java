class Program9{//Polymorphism - Method Overloading
    void displayMarks(int a){
        System.out.println(a);
    }
    void displayMarks(int a, int b){
        System.out.println(a+ " " +b);
    }
    void displayMarks(int a, double b){
        System.out.println(a+ " " +b);
    }
public static void main(String args[]){
    Program9 p=new Program9();
    p.displayMarks(10);
    p.displayMarks(10, 20);
    p.displayMarks(20, 3000.0);
}
}