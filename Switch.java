package fundamentals;

public class Switch {
  public static void main(String[] args) {
	  int n = 11;
	  switch(n%2) {
	  case 0 : {
		  System.out.println(n + " is an even");
		  break;
	  }
	  case 1 : {
		  System.out.println(n + " is an odd");
		  break;
	  }
	  default: {
		  System.out.println("I am happy:");
		  break;
	  }
	}
}
}
