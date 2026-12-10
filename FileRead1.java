// Write a Java program to read the contents of a text file named sample.txt using FileReader
import java.io.*;
class FileReader1{
public static void main(String args[]){
    try{
    FileReader fr=new FileReader("D:\\javapractice\\sample.txt");
    int ch;
    while((ch=fr.read())!=-1){//fr.read-read only one character from the file
        System.out.print((char)ch);//convert Integer to Character
    }
    fr.close();
}
    catch(IOException e){
        System.out.println(e.getMessage());
    }
    
}
}