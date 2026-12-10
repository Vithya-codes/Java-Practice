import java.util.*;
class HashMap3{
    public static void main(String args[]){
        HashMap<Integer,String> lang=new HashMap<>();
        lang.put(1,"Java");
        lang.put(2,"Python");
        lang.put(3,"C++");
        lang.put(4,"HTML");
        System.out.println("Programming languages:"+lang);
        for(Integer key: lang.keySet()){
         System.out.println(key+":"+lang.get(key)); 
        }
    }}
