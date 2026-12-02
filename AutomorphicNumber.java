package Programs;

import java.util.Scanner;

public class AutomorphicNumber {
  public static int automorphic(int n) {
	  int sq = n*n;
	  int temp = n ;
	  while(n > 0) {
	  if(n % 10 != sq % 10) {
		  return 0;
	  }
	  n = n / 10;
	  sq = sq / 10;
  }
  return 1;
}
  public static void main(String[] args) {
	  Scanner sc = new Scanner(System.in);
	  int n = sc.nextInt();
	  
	  if(automorphic(n) == 1) {
		  System.out.println("Automorphic");
	  }
	  else {
		  System.out.println("Not Automorphic");
	  }
  }
}
