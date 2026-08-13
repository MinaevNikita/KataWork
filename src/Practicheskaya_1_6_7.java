import java.util.regex.Pattern;

public class Practicheskaya_1_6_7 {
    public static void main(String[] args) {
        String name = "Nikita";
        System.out.println(name);
    }

    public static void parseAndPrintNumber(String number) {
        int value = Integer.parseInt(number);
        System.out.println(value / 2);
    }

    public static boolean isPalindrome(String text) {
        int left = 0;
        int right = text.length() - 1;
        String result = text.toLowerCase();

        while (left < right) {
            if (result.charAt(left) != result.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static boolean isGmailOrOutlook(String email) {
        Pattern p = Pattern.compile("^[A-Za-z0-9]+@(?:gmail\\.com|outlook\\.com)$");
        return p.matcher(email).matches();
    }
}
