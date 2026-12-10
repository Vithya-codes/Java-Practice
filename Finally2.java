class Finally2{
    public static void main(String args[]){
        try{
            int a=20;
            int b=0;//with an exception
            int c=a/b;
            System.out.println("Result:"+c);
        }
        catch(ArithmeticException e){
            System.out.println("Cannot divide by zero");
        }
        finally{
            System.out.println("Finally-Execution completed");
        }
    }
}