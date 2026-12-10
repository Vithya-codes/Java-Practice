//Question: Multiple Exceptions
class throws3{
    static void calculate() throws ArithmeticException{
        int a=50;
        int b=0;
        int c=a/b;
        System.out.println("Result:"+c);
    }
    public static void main(String args[]){
    try{
        calculate();
    }
    catch( ArithmeticException e){
        System.out.println("Cannot be divided by zero");
    }
    finally{
        System.out.println("Calculation completed");
    }
}
}