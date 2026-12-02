package Programs;
	import java.util.Scanner;

	public class StrongNumber {

	    public static int factorial(int num) {
	        int fact = 1;

	        for (int i = num; i > 0; i--) {
	            fact = fact * i;
	        }
	        return fact;
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
            System.out.println("enter a number:");
	        int num = sc.nextInt();
	        int temp = num;
	        int sum = 0;

	        while (num > 0) {
	            int digit = num % 10;
	            sum = sum + factorial(digit);
	            num = num / 10;
	        }

	        if (sum == temp) {
	            System.out.println("Strong Number");
	        } else {
	            System.out.println("Not A strong Number");
	        }

	        sc.close();
	    }
	}

