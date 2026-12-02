package Programs;

import java.util.Scanner;

public class neon {
  public static int neon(int n) {
	  int sq = n*n;
	  int sum = 0;
	  while(sq > 0) {
		  int digit = sq % 10;
		  sum = sum+digit;
		  sq = sq/10;
	  }
	  return sum == n ? 1:0;
  }
  public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	
	if(neon(n) == 1) {
		System.out.println("Neon Number");
	}
	else {
		System.out.println("Not a Neon Number");
	}
	}
}
