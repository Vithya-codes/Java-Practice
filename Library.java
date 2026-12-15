class Library{//library management system
    String libraryName;
    void displayLibraryName(){
        System.out.println("Library Name:"+libraryName);
    }
}
class Book extends Library{
    String bookName;
    void displayBookName(){
        System.out.println("Book Name:"+bookName);
    }
}
class Borrow extends Book{
    String studentName;
    int daysBorrowed;
    void displayBorrow(){
        displayLibraryName();
        displayBookName();
    System.out.println("Student Name:"+studentName);
    System.out.println("Days Borrowed:"+daysBorrowed);
    }
public static void main(String args[]){
    Borrow b=new Borrow();
    b.libraryName="Central Library";
    b.bookName="Java programming";
    b.studentName="Priya";
    b.daysBorrowed=7;
    b.displayBorrow();
}
}