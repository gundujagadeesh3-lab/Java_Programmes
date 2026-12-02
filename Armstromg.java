package Programs;

import java.util.Scanner;

public class Armstromg{

    public static int armstrong(int n) {
        int temp = n;
        int count = 0;
        int sum = 0;

        // Count the digits
        while (n > 0) {
            count++;
            n = n / 10;
        }

        n = temp;  // Restore original number

        // Calculate Armstrong sum
        while (n > 0) {
            int digit = n % 10;
            sum = sum + (int)Math.pow(digit, count);
            n = n / 10;
        }

        return sum == temp ? 1 : 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (armstrong(n) == 1) {
            System.out.println("Armstrong");
        } else {
            System.out.println("Not an Armstrong");
        }

        sc.close();
    }
}