package Programs;

import java.util.Scanner;

public class HcfofNumbers {

    public static int gcd(int a, int b) {

        while (b != 0) {
            int rem = a % b;
            a = b;
            b = rem;
        }

        return a;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter count of numbers:");
        int n = sc.nextInt();

        System.out.println("Enter numbers:");
        int hcf = sc.nextInt();

        for (int i = 1; i < n; i++) {
            int num = sc.nextInt();
            hcf = gcd(hcf, num);
        }

        System.out.println("HCF = " + hcf);

    }
}