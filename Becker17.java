// 21124
public class Becker17 {

    static String[] ones = {
            "", "one", "two", "three", "four",
            "five", "six", "seven", "eight", "nine"
    };

    static String[] teens = {
            "ten", "eleven", "twelve", "thirteen", "fourteen",
            "fifteen", "sixteen", "seventeen", "eighteen", "nineteen"
    };

    static String[] tens = {
            "", "", "twenty", "thirty", "forty",
            "fifty", "sixty", "seventy", "eighty", "ninety"
    };

    public static String toWords(int number) {

        if (number == 1000) {
            return "one thousand";
        }

        StringBuilder words = new StringBuilder();

        if (number >= 100) {
            words.append(ones[number / 100]).append(" hundred");

            number %= 100;

            if (number > 0) {
                words.append(" and ");
            }
        }

        if (number >= 20) {
            words.append(tens[number / 10]);

            number %= 10;

            if (number > 0) {
                words.append(" ");
            }
        } else if (number >= 10) {
            words.append(teens[number - 10]);
            number = 0;
        }

        if (number > 0) {
            words.append(ones[number]);
        }

        return words.toString();
    }

    public static void main(String[] args) {

        int total = 0;

        for (int i = 1; i <= 1000; i++) {
            String word = toWords(i);

            total += word.replace(" ", "").length();
        }

        System.out.println(total);
    }
}
