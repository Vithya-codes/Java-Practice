class throw1{
    public static void main(String[] args){
        int age=18;
        if(age<18){
            throw new ArithmeticException("Not Eligibe to vote");
        }
        else{
            System.out.println("eligible to vote");
        }
    }
}