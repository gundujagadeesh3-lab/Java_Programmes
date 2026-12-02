package Programs;

import java.util.Scanner;

public class fact {
   public static int factorial(int n) {
	   int fact = 1;
	   for(int i= 1; i <= n; i++) {
		   fact = fact * i;
	   }
	   return fact;
   }
   public static int factorial1(int r) {
	   int fact = 1;
	   for(int i= 1; i <= r; i++) {
		   fact = fact * i;
	   }
	   return fact;
   }
   public static int factorial2(int n, int r) {
	    int m = (n-r);
	    int fact = 1;
		   for(int i= 1; i <= m; i++) {
			   fact = fact * i;
		   }
		   return fact;
   }
   public static int perminations (int n, int r) {
	   return factorial(n) /  factorial2(n, r);
   }
   public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	int r = sc.nextInt();
	System.out.println(perminations(n, r));
}
}
