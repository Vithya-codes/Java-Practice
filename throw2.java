class throw2{ //using try-catch block
    public static void main(String args[]){
        int marks=35;
        try{
            if(marks<40){
                throw new ArithmeticException("Student failed");
            }
             System.out.println("Student passed");
        
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
        
    }
}