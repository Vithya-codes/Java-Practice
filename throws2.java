class throws2{
    static void checkNumber() throws IllegalArgumentException{
        int age=-5;
        if(age<0){
            throw new IllegalArgumentException("Invalid age");
        }
        else{
            System.out.println("Valid age");
        }
    }
public static void main(String args[]){
    try{
        checkNumber();
    }
    catch(IllegalArgumentException e){
        System.out.println(e.getMessage());
    }
}
       
    }
