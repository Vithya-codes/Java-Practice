import java.util.ArrayList;
class Array3{
    public static void main(String args[]){
        ArrayList<Integer> num=new ArrayList();
        num.add(10);
        num.add(20);
        num.add(30);
        num.add(40);
        num.add(50);
        System.out.println("Numbers:"+num);
        System.out.println(num.set(1,25));
        System.out.println(num.remove(3));
        System.out.println(num.size());
        System.out.println("updated list:"+num);
    }}