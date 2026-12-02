package Programs;

import java.util.Scanner;

public class Palindrome {
  public static int palindrome(int n) {
	  int rev = 0;
	  
	  while(n > 0) {
		  int digit = n % 10;
		  rev = rev*10+digit;
		  n = n/10;
	  }
	  return rev;
  }
  public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
     if(n == palindrome(n)) {
    	 System.out.println("palindrome");
     }
     else {
    	 System.out.println("not a palindrome");
     }
  }
}
