package fundamentals;

public class Sumdigit {
 public static void main(String[] args) {
	 int n = 1234567;
	 int sum = 0;
	 while(n > 0) {
		 int digit = n % 10;
		 sum += digit;
		 n/=10;
	 }
	 System.out.println(sum);
 }
}
