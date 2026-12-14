class Program4{
    String name;
    String dept;
    double cgpa;
    Program4(String name,String dept,double cgpa){//parameterized construtor
        this.name=name;//refer to instance varibles
        this.dept=dept;//this-refers to current object
        this.cgpa=cgpa;
    }
void display(){
    System.out.println("Name:"+name);
    System.out.println("Department:"+dept);
    System.out.println("CGPA:"+cgpa);
}
public static void main(String args[]){
    Program4 p1=new Program4("Anu","CSE",8.9);//declaring the values in the object
    Program4 p2=new Program4("yuvana","Cybersecurity",9.0);
    p1.display();
    p2.display();
}   
}
