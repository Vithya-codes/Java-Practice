class InvalidAgeException extends java.lang.Exception{
    InvalidAgeException(String message){
        super(message);
    }
}
class customException1{
    static void checkAge(int age) throws InvalidAgeException{
        if(age<18){
            throw new InvalidAgeException("Age is not eligible");
        }
        else{
            System.out.println("Eligible to vote");
        }
    }
    public static void main(String args[]){
        try{
            checkAge(18);
        }
        catch(InvalidAgeException e){
            System.out.println(e.getMessage());
        }
}
}