package Programs;

import java.util.Scanner;

public class MagicNumber {
   public static int magic(int num) {
	   while(num > 9) {
		   int sum = 0;
		   while(num > 0) {
			   int rem = num % 10;
			   sum += rem;
			   num = num/10;
		   }
		  num = sum;
	   }
	   return num;
   }
   public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int num = sc.nextInt();
	if(magic(num) == 1) {
		System.out.println("Magic Number");
	}
	else {
		System.out.println("Not Magic Number");
	}

   }
   
}
