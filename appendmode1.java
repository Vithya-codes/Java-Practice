import java.io.*;
class appendmode1{
    public static void main(String args[]){
        try{
        FileWriter fw=new FileWriter("employee.txt",true);// true is used for append mode
        fw.write("Employee Name: Priya\n");
        fw.write("Employee ID: 102\n");
        fw.write("Department: CSE\n");
        fw.write("Salary: 30000\n");
       
        fw.close();
         System.out.println("Data written successfully");
    }
    catch(IOException e){
        System.out.println(e.getMessage());
    }
}
}