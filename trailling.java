package Programs;

import java.util.Scanner;

public class trailling {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n = sc.nextInt();
		int fact = 1;
		for(int i=1;i<=n;i++) {
			fact = fact*i;
		}
		System.out.println(fact);
		int count =0;
		while(fact > 0 && fact%10==0) {
			count++;
			fact/=10;
			
		}
		System.out.println(count);	
	}

}
