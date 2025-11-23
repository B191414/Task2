package TASK2;

public class Q4 {
	 public static void main(String[] args) {
	        int a = 10, b = 20;

	        System.out.println("Before Swap: " + a + " " + b);

	        // Using third variable
	        int temp = a;
	        a = b;
	        b = temp;

	        System.out.println("After Swap (with temp): " + a + " " + b);

	        // Swap without third variable
	        a = a + b;
	        b = a - b;
	        a = a - b;

	        System.out.println("After Swap (no temp): " + a + " " + b);
	    }

}
