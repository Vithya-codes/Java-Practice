import java.io.*;// throws with a checked exception
class throws4{
    static void readFile() throws IOException{
        FileReader fr=new FileReader("sample.txt");
        System.out.println("file created successfully");
        fr.close();
    }
    public static void main(String args[]){
        try{
            readFile();
        }
        catch(IOException e){
            System.out.println("File error:"+e.getMessage());// if file is not found- error occurs
        }
       
    }

}