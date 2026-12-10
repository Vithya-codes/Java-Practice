import java.io.*;
class BufferedWriter1{
    public static void main(String args[]){
        try{
            BufferedWriter bw=new BufferedWriter(new FileWriter("employee.txt"));
            bw.write("Employee Name:Arun");
            bw.newLine(); // To separate each line
            bw.write("Employee Id:101");
            bw.newLine();
            bw.write("Department: IT");
            bw.newLine();
            bw.write("Salary:25000");
            bw.newLine();
            System.out.println("Data written successfully");
            bw.close();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}