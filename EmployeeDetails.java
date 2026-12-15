//Hybrid inheritance - It combines one or more inheritance.
class Person{
    String name;
    int age;
}
class Employee extends Person{
    int empId;
}
interface Salary{
    void displaySalary();
}
interface Project{
    void displayProject();
}
class EmployeeDetails extends Employee implements Salary,Project{
   
        double salary=90000;
        String project="Water Management System";
        public void displaySalary(){
            System.out.println("Salary:"+salary);
        }
        public void displayProject(){
            System.out.println("Project:"+project);
        }
 public static void main(String args[]){
    EmployeeDetails e1=new EmployeeDetails();
    e1.name="Anitha";
    e1.age=25;
    e1.empId=101;
    System.out.println("Name:"+e1.name);
    System.out.println("Age:"+e1.age);
    System.out.println("ID:"+e1.empId);
    e1.displaySalary();
    e1.displayProject();

    }
}