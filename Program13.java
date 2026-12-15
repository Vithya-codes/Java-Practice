class Employee{
    void calculateSalary(){
        System.out.println("Employee basic salary:25000");
    }
}
class Manager extends Employee{
    void calculateSalary(){
        System.out.println("Manager Salary:50000");
    }
}
public class Program13{
    public static void main(String args[]){
        Manager m=new Manager();
        m.calculateSalary();
    }
}