class UniversityMember{// college management system
    String name;
    int id;
    void displayMember(){
        System.out.println("Name:"+name);
        System.out.println("ID:"+id);
    }
}
class Student extends UniversityMember{
    String dept;
    void displayDept(){
        displayMember();
        System.out.println("Department:"+dept);
    }
}
class Professor extends UniversityMember{
    String subject;
    void displaySub(){
        displayMember();
        System.out.println("Subject:"+subject);
    }
}
class Main2{
    public static void main(String args[]){
        Student s=new Student();
        s.name="Anitha";
        s.id=301;
        s.dept="CSE";
        Professor p=new Professor();
        p.name="Dr. Kalai";
        p.id=5501;
        p.subject="Cyber fundamentals";
        s.displayDept();
        p.displaySub();
    }
}
