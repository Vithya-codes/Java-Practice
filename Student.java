class Student{//Single inheritance using Student Examination System
    String StudentName;
    int regNo;
    void displayDetails(){
        System.out.println("Student Name:"+StudentName);
        System.out.println("Register Number:"+regNo);
    }
}
class Result extends Student{
    int javaMark;
    int pythonMark;
    void displayMark(){
        displayDetails();
        int total=javaMark+pythonMark;
        System.out.println("Java Mark:"+javaMark);
        System.out.println("Python Mark:"+pythonMark);
        System.out.println("Total Marks:"+total);
    }
public static void main(String args[]){
    Result r=new Result();
    r.StudentName="Priya";
    r.regNo=101;
    r.javaMark=85;
    r.pythonMark=90;
    r.displayMark();
}
}