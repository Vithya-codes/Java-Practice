class Person{
    protected String name="Anu";
    void display(){
        System.out.println("Name:"+name);
    }
}
public class Program24{
    public static void main(String args[]){
        Person p=new Person();
        p.display();
    }
}