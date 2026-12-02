package Programs;

    public class Lcm {
	    public static void main(String[] args) {
	    	
	        int a = 24;
	        int b = 12;

	        int x = a;
	        int y = b;

	        while (b != 0) {
	            int rem = a % b;
	            a = b;
	            b = rem;
	        }

	        int GCD = a;
	        int LCM = (x * y) / GCD;
            
	        System.out.println("LCM = " + LCM);

	    }
	}
