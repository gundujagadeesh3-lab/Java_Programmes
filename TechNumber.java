package Programs;

public class TechNumber {

    public static void main(String[] args) {

        int n = 2025;
        int original = n;
        int count = 0;
        int temp = n;

        while(temp > 0) {
            count++;
            temp /= 10;
        }

        if(count % 2 == 0) {

            int divisor = 1;

            for(int i = 1; i <= count/2; i++) {
                divisor = divisor * 10;
            }

            int first = n / divisor;
            int second = n % divisor;

            int sum = first + second;
            int square = sum * sum;

            if(square == original) {
                System.out.println("Tech Number");
            }
            else {
                System.out.println("Not a Tech Number");
            }
        }
        else {
            System.out.println("Not a Tech Number");
        }
    }
}