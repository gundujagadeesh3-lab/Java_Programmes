package JavaPrograms;

import java.util.Scanner;

public class GcdOfnumbers {
   public static int gcdN(int[] arr) {
	   int gcd = arr[0];
	   for(int i=1; i < arr.length; i++) {
		   int a = gcd;
		   int b = arr[i];
		   while(b != 0) {
			   int t = a % b;
			   a = b;
			   b = t;
		   }
		   g = a;
	   }
	   return g;
   }
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];

		System.out.println("Enter array elements:");

		for(int i = 0; i < n; i++) {
		    arr[i] = sc.nextInt();
		}
		System.out.println(gcdN(g));
	}
}
