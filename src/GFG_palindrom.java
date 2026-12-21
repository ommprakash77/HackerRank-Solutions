public class GFG_palindrom{
        public static boolean isPalindrome(int n) {
            n = Math.abs(n);
            int original = n;
            int rev = 0;

            while(n > 0) {
                int rem = n % 10;
                rev = rev * 10 + rem;
                n = n / 10;
            }

            return original == rev;
        }

        public static void main(String[] args) {
            int n = -121;
            boolean result = isPalindrome(n);

            System.out.println(result);
        }
    }


