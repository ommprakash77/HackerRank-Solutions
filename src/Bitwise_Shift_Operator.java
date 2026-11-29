import java.util.*;
public class Bitwise_Shift_Operator {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int a = sc.nextInt();
            int b = sc.nextInt();

            int rightshift=a>>b;
            int leftshift=a<<b;

            System.out.println(rightshift+" "+leftshift);

            // code here

        }
    }
