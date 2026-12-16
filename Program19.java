//Interface with Variables
interface college{
    int fees=50000;
}
class SBI implements college{
    void display(){
        System.out.println("Fees:"+fees);
    }
}
public class Program19{
    public static void main(String args[]){
        SBI s=new SBI();
        s.display();
    }
}