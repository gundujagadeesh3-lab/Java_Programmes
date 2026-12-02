package Programs;

import java.util.Scanner;

public class DisariumNumber {

    public static boolean disarium(int num) {

        int original = num;
        int count = 0;
        int temp = num;
        while(temp > 0) {
            count++;
            temp = temp / 10;
        }

        int sum = 0;
        temp = num;
        while(temp > 0) {

            int rem = temp % 10;

            int power = 1;

            for(int i = 1; i <= count; i++) {
                power = power * rem;
            }

            sum = sum + power;
            count--;
            temp = temp / 10;
        }

        return sum == original;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        if(disarium(num)) {
            System.out.println("Disarium Number");
        }
        else {
            System.out.println("Not a Disarium Number");
        }

        sc.close();
    }
}