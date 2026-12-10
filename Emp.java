class Emp{
    int salary=25000;//Instance Varible- declared inside the main method
    static String company="ABC";//Static variable- declared using static keyword
    void details(){
    int bonus=5000;// Local variable
    System.out.println(salary);
    System.out.println(company);
    System.out.println(bonus);
    }
public static void main(String args[]){
    Emp e=new Emp();
    e.details();
}
}