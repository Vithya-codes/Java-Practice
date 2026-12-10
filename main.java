class Main {

    int a = 20;          // Instance variable
    static int b = 20;   // Static variable

    public static void main(String args[]) {

        int c = 30;      // Local variable

        Main o = new Main();

        System.out.println("Instance variable: " + o.a);
        System.out.println("Static variable: " + b);
        System.out.println("Local variable: " + c);
    }
}