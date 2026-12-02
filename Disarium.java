package JavaPrograms;

import java.util.Scanner;

public class Disarium {
    public static int CountOfdigits(int n) {
    	int count = 0;
    	int temp = n;
    	while(temp > 0) {
    		count++;
    		temp = temp/10;
    	}
    	return count;
    }
     public static int SumOfDigits(int n) {
    	 int sum = 0;
    	 int count = CountOfdigits(n);
    	 while(n > 0) {
    	 int rem = n % 10;
    	 int power = 1;
    	 for(int i=1; i <= count; i++) {
    		 power = power * rem;
    	 }
    	   sum = sum + power;
    	   count--;
    	   n = n/10;
    	 }
    	 return sum;
     }
     public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		if (SumOfDigits(n) == n) {
            System.out.println("Disarium Number");
        } else {
            System.out.println("Not a Disarium Number");
        }

	}
}
