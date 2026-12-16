//Interface with return type
interface Calculator{
    int add(int a,int b);
}
class Addition implements Calculator{
   public int add(int a, int b){
        return a+b;
    }
}
public class Program21{
    public static void main(String args[]){
        Addition a=new Addition();
       int result=a.add(10,20);
       System.out.println("Addition:"+result);
    }
}