class Program10{//Method overloading
    void calculate(int a, int b){
        System.out.println(a + b);
    }
    void calculate(double a, double b){
        System.out.println(a + b);
    }
    void calculate(int a, int b, int c){
        System.out.println(a * b * c);
    }
public static void main(String args[]){
    Program10 p=new Program10();
    p.calculate(10, 20);
    p.calculate(10.5, 20.5);
    p.calculate(2, 3, 4);
}
}
