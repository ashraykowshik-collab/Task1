import java.util.Scanner;

public class eo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read an integer from the user
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Check if the number is even or odd
        if (num % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }

        sc.close();
    }
}
