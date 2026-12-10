class Student{
    int age=19; // Instance Variable
    static int count=5; // static variable
    void display(){
        int marks=95;
        System.out.println(age);
        System.out.println(count);
        System.out.println(marks);
    }
public static void main(String args[]){
   
     Student s=new Student();
     s.display();
}
}
