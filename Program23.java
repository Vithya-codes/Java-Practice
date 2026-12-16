class Student{
    public String name="Anu";
    private int age=20;
    void display(){
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
    }
}
public class Program23{
    public static void main(String args[]){
        Student s=new Student();
        s.display();
    }
}