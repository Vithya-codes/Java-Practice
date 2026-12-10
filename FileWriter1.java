//File Handling- Writing
import java.io.*;
class FileWriter1{
    public static void main(String args[]){
        try{
            FileWriter fw=new FileWriter("studentdetails.txt");
            fw.write("Student Name: Anitha\n");
            fw.write("Department: Computer Science and Engineering\n");
            fw.write("Year:2nd year\n");
            fw.write("College:IBSE\n");
            fw.close();
        
        System.out.println("Data written successfully");
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}