import java.util.Scanner;
public class NumberOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose an operation:");
        System.out.println("1. Find the sum of all numbers divisible by 2 and 3 between 1 and n");
        System.out.println("2. Print all divisors of n");
        System.out.print("Enter your choice (1 or 2): ");
        int choice = sc.nextInt();
        System.out.print("Enter a number n: ");
        int n = sc.nextInt();

        switch (choice) {
            case 1:
                int sum = 0;
                for (int i = 1; i <= n; i++) {
                    if (i % 2 == 0 && i % 3 == 0) { 
                        sum += i;
                    }
                }
                System.out.println("The sum of numbers divisible by 2 and 3 between 1 and " + n + " is: " + sum);
                break;
            case 2:
                System.out.println("The divisors of " + n + " are:");
                for (int i = 1; i <= n; i++) {
                    if (n % i == 0) {
                        System.out.print(i + " ");
                    }
                }
                System.out.println(); 
                break;

            default:
                System.out.println("Invalid choice!");
        }
        sc.close();
    }
}
