import java.io.*;
class BufferedReader1{
    public static void main(String args[]){
        try{
            BufferedReader br=new BufferedReader(new FileReader("D:\\javapractice\\BufferedReadertextfile.txt"));
            String line;
            while((line=br.readLine())!=null){
                System.out.println(line);
            }
            br.close();
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}