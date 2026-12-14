// to create objects using methods
class Program1{
    String name;//declaring the variables
    int rollno;
    void display(){//methods
        System.out.println("Name:"+name);
        System.out.println("Roll No:"+rollno);
    }

public static void main(String args[]){
    Program1 p1=new Program1();//creating objects
    p1.name="Anitha";
    p1.rollno=101;
    Program1 s2=new Program1();//another object
    s2.name="Anu";
    s2.rollno=102;
    p1.display();//calling methods
    s2.display();
}
}