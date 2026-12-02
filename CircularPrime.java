package Programs;
import java.util.Scanner;

public class CircularPrime {

	    public static int countOfDigits(long n) {
	        int count = 0;

	        while(n > 0) {
	            count++;
	            n = n / 10;
	        }
	        return count;
	    }

	    public static long divisor(int count) {
	        long divisor = 1;

	        for(int i = 0; i < count - 1; i++) {
	            divisor = divisor * 10;
	        }
	        return divisor;
	    }

	    public static long rotate(long n) {
	        int count = countOfDigits(n);
	        long divisor = divisor(count);

	        long last = n % 10;
	        long remaining = n / 10;

	        return last * divisor + remaining;
	    }

	    public static boolean prime(long n) {
	        if(n <= 1)
	            return false;

	        for(int i = 2; i < n; i++) {
	            if(n % i == 0) {
	                return false;
	            }
	        }
	        return true;
	    }

	    public static boolean circularPrime(long n) {
	        int count = countOfDigits(n);

	        for(int i = 0; i < count; i++) {
	            if(prime(n) == false) {
	                return false;
	            }
	            n = rotate(n);
	        }
	        return true;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);-
	        long n = sc.nextLong();

	        System.out.println(circularPrime(n) ? "Circular Prime" : "Not Circular Prime");
	    }
	}

