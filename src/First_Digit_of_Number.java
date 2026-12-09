public class First_Digit_of_Number {

    public int firstDigit(int n) {
        while (n > 9) {
            n = n / 10;
        }
        return n;
    }

    public static void main(String[] args) {

        First_Digit_of_Number obj = new First_Digit_of_Number();
        int result = obj.firstDigit(876);
        System.out.println(result);
    }
}