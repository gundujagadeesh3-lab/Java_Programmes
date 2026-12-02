package Programs;

import java.util.Scanner;

public class Product {
   public static int productOfDigits(int n) {
	   int prod = 1;
	   while(n > 0) {
		   int digit = n % 10;
		   prod = prod * digit;
		   n = n / 10;
	   }
	   return prod;
   }
   public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	
	System.out.println(productOfDigits(n));
}
}
