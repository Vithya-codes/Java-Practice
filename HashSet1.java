import java.util.HashSet;
class HashSet1{
    public static void main(String args[]){
        HashSet<String> fruits=new HashSet<>();
        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Orange");
        fruits.add("Apple");
        fruits.add("Banana");
        System.out.println("Fruits:"+ fruits);
    }
}