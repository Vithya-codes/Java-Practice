import java.util.*;
class FruitSet {
    public static void main(String args[]) {

        HashSet<String> fruits = new HashSet<>();

        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Orange");
        fruits.add("Banana");
        fruits.add("Apple");

        System.out.println("Fruits: " + fruits);
        System.out.println("Total fruits: " + fruits.size());

        System.out.println("Mango exists: " + fruits.contains("Mango"));

        fruits.remove("Orange");

        System.out.println("Updated fruits: " + fruits);
    }
}