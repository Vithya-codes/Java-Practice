class Finally1{
    public static void main(String args[]){
        try{
            int a=10;
            int b=2; // without any exception
            int c=a/b;
            System.out.println("Result:"+c); 
        }
        catch(ArithmeticException e){
            System.out.println("Error has occured");
        }
        finally{
            System.out.println("Finally block executed"); 
        }
    }
}