class throw3{ // positive or negative number
    public static void main(String args[]){
        int number=-5;
        try{
            if(number<0){
                throw new ArithmeticException("Negative numbers are not allowed");
            }
            System.out.println("Valid number");
        }
        catch(ArithmeticException e){
           System.out.println(e.getMessage()); 
        }
    }
}