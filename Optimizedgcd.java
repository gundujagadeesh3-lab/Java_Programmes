package Programs;

	public class Optimizedgcd {

	    public static void main(String[] args) {

	        int a = 24;
	        int b = 12;

	        while (b != 0) {
	            int rem = a % b;
	            a = b;
	            b = rem;
	        }

	        int GCD = a;
	        int LCM = (a * b) / GCD;

	        System.out.println("GCD = " + GCD);
	        System.out.println("LCM = " + LCM);
	    }
	}