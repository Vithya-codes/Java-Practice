//Access modifiers
class Employee{
    private double salary=50000;
    void display(){
        System.out.println("Salary:"+salary);
    }
}
public class Program22{
    public static void main(String args[]){
        Employee e=new Employee();
        e.display();
    }
}