package JavaPrograms;

import java.util.Scanner;

public class TechNumber {
     public static int CountOfdigits(int n) {
    	 int count = 0;
    	 while(n > 0) {
    		 count++;
    		 n=n/10;
    	 }
    	 return count;
     }
     public static int divisor(int n) {
    	 int divisor = 1;
    	 for(int i=0;i<(CountOfdigits(n))/2;i++) {
    		 divisor = divisor*10;
    	 }
    	 return divisor;
     }
    public static boolean square(int n) {
    	int original = n;
    	if (CountOfdigits(n) % 2 != 0) {
    		return false;
    	}
    	int ld = n % divisor(n);
    	int fd = n / divisor(n);
    	int sum = ld + fd;
    	int square = sum * sum;
    	
    	return square == original;
    	
    }
    
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		if (square(n)) {
            System.out.println("Tech Number");
        } else {
            System.out.println("Not a Tech Number");
        }

}
}
