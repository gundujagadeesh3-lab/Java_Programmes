package Programs;

public class Coprime {

   public static void main(String[] args) {
	int a = 8;
	int b = 15;
	
	while (b != 0) {
		int rem = a % b;
		a = b;
		b = rem;
	}
	if(a == 1) {
		System.out.println("Coprime");
	}
	else {
		System.out.println("No coprime");
	}
  }
}
