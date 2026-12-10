class Cal{
    static int area(int side){
        return side * side;
    }
    static int area(int length,int breadth){
        return 2*(length+breadth);
    }
public static void main(String args[]){
    int result = area(4);
    int result2=area(2,4);
    System.out.println("Area of square:"+result);
    System.out.println("Area of rect:"+result2);
}
}