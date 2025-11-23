package TASK2;

public class Q19 {
	public static void main(String[] args) {
        String a = "Hello";
        String b = "World";

        System.out.println("Before Swap: " + a + " " + b);

        a = a + b;
        b = a.substring(0, a.length() - b.length());
        a = a.substring(b.length());

        System.out.println("After Swap: " + a + " " + b);
    }
}
