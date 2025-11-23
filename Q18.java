package TASK2;

public class Q18 {
	public static void main(String[] args) {
        String firstName = "Venky";
        String lastName = "Reddy";

        String full = firstName + " " + lastName;
        System.out.println("Full Name: " + full);

        // Count characters manually
        int count = 0;
        for (char ch : full.toCharArray()) {
            if (ch != ' ')
                count++;
        }

        System.out.println("Character Count = " + count);
    }

}
