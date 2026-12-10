class throw4{//using another exception IllegalArgumentException
    public static void main(String args[]){
        int age=-2;
        try{
            if(age<0){
          throw new IllegalArgumentException("Age cannot be negative");
        }
    
        System.out.println("Valid age");
    }

        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}