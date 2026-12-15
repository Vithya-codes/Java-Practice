abstract class Employee{
    String employeeName;
    abstract void calculateSalary();
    void displayName(){
        System.out.println("Employee Name:"+employeeName);
    }
}
class FullTimeEmployee extends Employee{
    void calculateSalary(){
        System.out.println("Monthly Salary:45000");
    }
}
class Program15{
    public static void main(String args[]){
        FullTimeEmployee f=new FullTimeEmployee();
        f.employeeName="Arun";
        f.displayName();
        f.calculateSalary();
    }
}