import java.util.Scanner;
public class DivisibilityCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Check divisibility
        if (num % 5 == 0 && num % 7 == 0) {   
            if (num % 11 != 0) {              
                System.out.println(num + " is divisible by both 5 and 7 but not by 11.");
            } else {
                System.out.println(num + " is divisible by 5, 7 and also by 11.");
            }
        } else {
            System.out.println(num + " is not divisible by both 5 and 7.");
        }
        
        sc.close();
    }
}
