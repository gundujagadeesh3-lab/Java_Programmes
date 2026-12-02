package fundamentals;

public class ArrayExample {
  public static void main(String[] args) {
	  int[] a = new int[5];
	  System.out.println(a);
	  a[0] = 100;
	  a[1] = 200;
	  a[2] = 300;
	  System.out.println(a[0]);
	  System.out.println(a[1]);
	  System.out.println(a[2]);
	  System.out.println("Length of Array:"+a.length);
	  
	  String[] b = new String[2];
	  b[0] = "balaji";
	  b[1] = "raju";
	  System.out.println(b[0]);
	  System.out.println(b[1]);
  }
}
