import java.util.ArrayList;
class array7{
    public static void main(String args[]){
        ArrayList<String> students=new ArrayList<>();
        students.add("Aruna");
        students.add("Vinu");
        students.add("Minal");
        students.add("Shya");
        students.add("Vithya");
        System.out.println("All names:"+students);
        students.set(1,"Mythili");
        System.out.println("Updated student list:"+students);
        students.remove(3);
        System.out.println("List:"+students);
        System.out.println("Is Vithya in list:"+students.contains("Vithya"));
        System.out.println("Final list:"+students);     

    }
}