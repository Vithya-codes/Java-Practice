class throws1{
    static void divide() throws ArithmeticException{
        int a=20;
        int b=0;
        int c=a/b;
        System.out.println("Result:"+c);
    }
    public static void main(String args[]){
        try{
            divide();//methodName-divide() is called in try block
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
    }
}