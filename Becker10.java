// 142913828922
public class Becker10 {
      public static void main(String[] args) {
        int limit = 2_000_000;
        boolean[] isPrime = new boolean[limit];

        for (int i = 2; i < limit; i++) {
            isPrime[i] = true;
        }

        for (int p = 2; p * p < limit; p++) {
            if (isPrime[p]) {
                for (int multiple = p * p; multiple < limit; multiple += p) {
                    isPrime[multiple] = false;
                }
            }
        }

        long sum = 0;

        for (int i = 2; i < limit; i++) {
            if (isPrime[i]) {
                sum += i;
            }
        }

        System.out.println(sum);
    }
}
