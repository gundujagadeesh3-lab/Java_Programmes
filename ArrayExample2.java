package fundamentals;
import java.util.*;

public class ArrayExample2 {
	  public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size:");
		  int[] a = new int[sc.nextInt()];
		  System.out.println(a);
		  System.out.println("Enter the values:");
		  for(int i=0;i<=a.length-1;i++) {
			  a[i] = sc.nextInt();
		  }
		  for(int i=0;i<=a.length-1;i++) {
			  System.out.println(a[i]+" ");
		  }
	  }
}
