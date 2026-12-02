package fundamentals;

public class Product {
	public static void main(String[] args) {
	  int num = 99;
	  int Product = 1;
	    while(num>0) {
	    int digit = num%10;
	    Product *= digit;
		num /= 10;
 }
    System.out.println(Product);
 }
}
