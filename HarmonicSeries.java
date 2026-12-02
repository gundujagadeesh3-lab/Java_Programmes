package Programs;

public class HarmonicSeries {

    public static void main(String[] args) {

        double sum = 0;
        int n = 8;

        for(int i = 1; i <= n; i++) {
            sum = sum + 1.0/i;
        }

        System.out.println(sum);
    }
}