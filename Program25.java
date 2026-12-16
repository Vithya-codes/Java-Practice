class College{
    String collegeName="ABC College";
    void display(){
        System.out.println("College Name:"+collegeName);
    }
}
public class Program25{
    public static void main(String args[]){
        College c=new College();
        c.display();
    }
}