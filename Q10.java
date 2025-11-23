package TASK2;

public class Q10 {
	public static void main(String[] args) {
        int m1 = 80, m2 = 75, m3 = 90, m4 = 85, m5 = 95;

        int total = m1 + m2 + m3 + m4 + m5;
        float avg = total / 5f;
        float percentage = (total / 500f) * 100;

        System.out.println("Total: " + total);
        System.out.println("Average: " + avg);
        System.out.println("Percentage: " + percentage);
    }

}
