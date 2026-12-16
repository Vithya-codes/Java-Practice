//Multiple Inheritance using interfaces
interface Camera{
    void takePhoto();
}
interface MusicPlayer{
    void playMusic();
}
class SmartPhoto implements Camera, MusicPlayer{
    public void takePhoto(){
        System.out.println("Photo Captured");
    }
    public void playMusic(){
        System.out.println("Music playing");
    }
}
public class Program20{
    public static void main(String args[]){
        SmartPhoto sp=new SmartPhoto();
        sp.takePhoto();
        sp.playMusic();
    }
}