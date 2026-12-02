package fundamentals;

public class TwoDArrays {
  public static void main(String[] args) {
	   int[][] a = new int[3][3];
	   System.out.println("Before Updating");
	   for(int row = 0; row < a.length;row++) {
	for(int column = 0; column < a[row].length; column++) {
       System.out.print(a[row][column] + " ");
	   }
	   System.out.println();
	   }
	   a[0][0] = 10;
	   a[0][1] = 20;
	   a[0][2] = 30;
       
	   a[1][0] = 40;
	   a[1][1] = 50;
	   a[1][2] = 60;
	   
	   a[2][0] = 70;
	   a[2][1] = 80;
	   a[2][2] = 90;
	   System.out.println("After Updating");
	   for(int row = 0; row < a.length;row++) {
	for(int column = 0; column < a[row].length; column++) {
       System.out.print(a[column][row] + " ");
	   }
	   System.out.println();
	   }
}
}