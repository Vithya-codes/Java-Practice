class Program2{
    String name;
    int salary;
    void display(){
        System.out.println("Name:"+name);
        System.out.println("Salary:"+salary);
    }
    public static void main(String args[]){
        Program2 p1=new Program2();
        p1.name="Vinu";
        p1.salary=56000;
        Program2 p2=new Program2();
        p2.name="Mayuri";
        p2.salary=67000;
        p1.display();
        p2.display();
    }
}