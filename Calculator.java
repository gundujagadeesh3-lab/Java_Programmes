package fundamentals;

public class Calculator {
  public static int add(int a, int b) {
	  return a+b;
  }
  public static int sub(int a, int b) {
	  return a-b;
  }
  public static int mul(int a, int b) {
	  return a*b;
  }
  public static int div(int a, int b) {
	  return a/b;
  }
  public static int mod(int a, int b) {
	  return a%b;
  }
  public static void main(String[] args) {
	  System.out.println(Calculator.add(10,20));
	  System.out.println(Calculator.sub(20,10));
	  System.out.println(Calculator.mul(10,20));
	  System.out.println(Calculator.div(20,2));
	  System.out.println(Calculator.mod(20,2));
  }
}
