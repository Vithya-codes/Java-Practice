//Employee Salary Management-Encapsulation
class Program8{
    private String EmpName;
    private int empId;
    private double salary;
    public void setName(String EmpName){
        this.EmpName=EmpName;
    }
    public void setId(int empId){
        this.empId=empId;
    }
    public void setSal(double salary){
        if(salary>=0 && salary<=100000){
        this.salary=salary;
    }
    else{
        System.out.println("Invalid salary");
    }
}
    public String getName(){
        return EmpName;
    }
    public int getId(){
        return empId;
    }
    public double getSal(){
        return salary;
    }
public static void main(String args[]){
    Program8 p1=new Program8();
    Program8 p2=new Program8();
    p1.setName("Arun");
    p1.setId(101);
    p1.setSal(50000);
    System.out.println("Employee 1:"+p1.getName());
    System.out.println("ID:"+p1.getId());
    System.out.println("Salary:"+p1.getSal());
    p2.setName("Priya");
    p2.setId(102);
    p2.setSal(75000);
    System.out.println("Employee 2:"+p2.getName());
    System.out.println("ID:"+p2.getId());
    System.out.println("Salary:"+p2.getSal());
}
}