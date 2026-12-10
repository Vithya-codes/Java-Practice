import java.util.ArrayList;
class array6{
    public static void main(String args[]){
        ArrayList<String> fruits=new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Orange");
        fruits.add("Banana");
        for(String f:fruits){
            System.out.println(f);
        }
        System.out.println("Is Mango present?:"+fruits.contains("Mango"));
        System.out.println("Is Grapes present?:"+fruits.contains("Grapes"));
        System.out.println("Total fruits:"+fruits.size());
    }
}