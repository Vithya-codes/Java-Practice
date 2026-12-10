import java.util.*;
class HashMap2{
    public static void main(String args[]){
        HashMap<Integer,String> students=new HashMap<>();
        students.put(1,"Arun");
        students.put(2,"Priya");
        students.put(3,"Vithya");
        students.put(4,"Rahul");
        System.out.println("Students list:"+students);
        System.out.println("Students list:"+students.get(3));
        System.out.println("Students list:"+students.get(1));
    }
}