import java.util.ArrayList;
class Array2{
    public static void main(String args[]){
        ArrayList<Integer> num=new ArrayList();
        num.add(10);
        num.add(20);
        num.add(30);
        num.add(40);
        num.add(50);
        System.out.println("Numbers:"+num);
        System.out.println("First element:"+num.get(0));
        System.out.println("Third element:"+num.get(2));
        System.out.println("Last element:"+num.get(4));
    }}