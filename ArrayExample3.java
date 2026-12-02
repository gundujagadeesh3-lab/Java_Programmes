package fundamentals;

public class ArrayExample3 {
  public static int[] demo(int[] a) {
	  int product = 1;
	  for(int i=0; i <= a.length-1;i++) {
		  product*=a[i];
	  }
	  System.out.println(product);
	  return a;
	  
  }
  public static void main(String[] args) {
	  int[] a = {10,20,30};
	  int[] aa = demo(a);
	  for(int i=0;i<aa.length;i++) {
		  System.out.print(aa[i] + " ");
	  }
  }
}
