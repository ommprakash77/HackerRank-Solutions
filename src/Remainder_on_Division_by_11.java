public class Remainder_on_Division_by_11 {
        public static void main(String[] args) {

            String s = "1345";
            int remainder = 0;
            for (int i = 0; i < s.length(); i++) {
                int digit = s.charAt(i) - '0';
                remainder = (remainder * 10 + digit) % 11;
            }
            System.out.println(remainder);
        }
    }

