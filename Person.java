//Multi-level inheritance -> grandparent -parent and child class
class Person{//first class
    String name;
    void displayName(){
        System.out.println("Name:"+name);
    }
}
class Student extends Person{//second class inherits from first
    int regNo;
    void displayregNo(){
        System.out.println("Register number:"+regNo);
    }
}
class Exam extends Student{//third class inherits from the second
    int mark;
    void displayDetails(){
        displayName();
        displayregNo();
        System.out.println("Mark:"+mark);
    }
public static void main(String args[]){
    Exam e=new Exam();
    e.name="Priya";
    e.regNo=101;
    e.mark=90;
    e.displayDetails();
}
}
//output run by 
// del *.class
// javac Person.java
//java Exam