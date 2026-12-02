package JavaPrograms;

import java.util.Scanner;

public class Binary {
   public static int decimal(int n) {
	   int binary = 0;
	   int place = 1;
	   while(n > 0) {
		   int r = n % 8;
		   binary = binary + r*place;
		   place = place*10;
		   n = n/8;
	   }
	   return binary;
}
   public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	System.out.println(decimal(n));
}
}

