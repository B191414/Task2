package TASK2;

public class Q9 {
	static int staticVar = 100;   // static variable
    int instanceVar = 200;        // instance variable

    void display() {
        int localVar = 300;       // local variable
        System.out.println("Local: " + localVar);
        System.out.println("Instance: " + instanceVar);
        System.out.println("Static: " + staticVar);
    }

    public static void main(String[] args) {
        Q9 obj = new Q9();
        obj.display();
    }
}
