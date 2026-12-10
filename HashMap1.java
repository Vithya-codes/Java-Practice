import java.util.HashMap;
class HashMap1{
    public static void main(String args[]){
        HashMap<Integer,String> employees = new HashMap<>();
        employees.put(101,"Arun");
        employees.put(102,"Priya");
        employees.put(103,"Vithya");
        employees.put(104,"Rahul");
    System.out.println("Employee details:"+employees);
    System.out.println("103 key exits or not:"+employees.containsKey(103));
    System.out.println("105 key exits or not:"+employees.containsKey(105));
    employees.remove(102);
    System.out.println("Removed list:"+employees);
    System.out.println("final map:"+employees);
    System.out.println("Total number of emp's:"+employees.size());
}}