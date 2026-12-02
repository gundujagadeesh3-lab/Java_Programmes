package JavaPrograms;

import java.util.Scanner;

public class MagicNumber {
    public static int magic(int n) {
    	while(n > 9) {
    		int sum = 0;
    		while(n > 0) {
    		 int rem = n % 10;
    		 sum = sum + rem;
             n = n/10;
    		}
    		n = sum;
    	}
    	return n;
    }
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		if(magic(n) == 1) {
			System.out.println("Magic Number");
		}
		else {
			System.out.println("Not Magic Number");
		}
	}
}
