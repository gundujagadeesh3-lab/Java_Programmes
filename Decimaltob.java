package Programs;

public class Decimaltob {
  public static void main(String[] args) {
	int n = 10;
	int place = 1;
	int binary = 0;
	while(n > 0) {
	int rem = n%10;
	binary += rem*place;
	place = place*10;
	
}
}
