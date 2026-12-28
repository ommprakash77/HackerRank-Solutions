public class Armstrong_gfg_repeat3 {
        public static boolean armstrongNumber(int n) {

            int original = n;
            int temp = n;
            int count = 0;
            int sum = 0;
            while (temp > 0) {
                count++;
                temp = temp / 10;
            }
            while (n > 0) {
                int rem = n % 10;
                sum = sum + (int) Math.pow(rem, count);
                n = n / 10;
            }
            return sum == original;
        }

        public static void main(String[] args) {
            int n = 153;
            System.out.println(armstrongNumber(n));
        }
    }


