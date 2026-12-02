package Programs;
public class factorial {
    public static void main(String[] args) {
        int n = 10;
        int a = 0;
        int b = 1;
        int target = 28;
        boolean found = false;
        while(a < target){
            System.out.print(a + " " );

            if (a == target) {
                found = true;
            }

            int sum = a + b;
            a = b;
            b = sum;
        }

        if (found) {
            System.out.println("Found");
        } else {
            System.out.println("Not found");
        }
    }
}