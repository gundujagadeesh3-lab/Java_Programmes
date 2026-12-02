package Programs;

import java.util.Scanner;

public class EMIRP {
  
	public static boolean prime(int n) {
		int count = 0;
		for(int i=1; i <= n; i++) {
			if(n % i == 0)
				count++;
		}
		return count == 2;
	}
	
	public static int reverse (int n) {
		int rev = 0;
		
		while(n != 0) {
			int digit = n % 10;
			rev = rev * 10 + digit;
			n = n/10;
		}
		return rev;
	}
	
	public static boolean emirp(int n) {
		int rev = reverse(n);
		return prime(n) && prime(rev) && rev != n;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		System.out.println(emirp(n)? n + " is Emirp Number" : n + " is Not a Emirp Number");
	}
}


