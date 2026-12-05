// 232792560
public class Becker5 {
    public static void main(String[] args) {
        long answer = 1;

        for (int number = 1; number <= 20; number++) {

            long a = answer;
            long b = number;

            while (b != 0) {
                long temp = b;
                b = a % b;
                a = temp;
            }

            long gcd = a;

            
            answer = (answer * number) / gcd;
        }

        System.out.println(answer);
    }
}
