public class NumberClassifier {

    public static String classifyNumbers(int[] arr) {
        int even = 0;
        int odd = 0;

        for (int num : arr) { // vòng lặp
            if (num % 2 == 0) { // rẽ nhánh
                even++;
            } else {
                odd++;
            }
        }

        if (even > odd) {
            return "More even numbers";
        } else if (odd > even) {
            return "More odd numbers";
        } else {
            return "Equal even and odd numbers";
        }
    }
}