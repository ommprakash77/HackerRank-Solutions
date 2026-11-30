import java.util.*;

public class Without_Loop {

    public void printTillN(int n) {

        if(n == 0) {
            return;
        }

        printTillN(n - 1);
        System.out.print(n + " ");
    }

    public static void main(String[] args) {

        Without_Loop obj = new Without_Loop();
        obj.printTillN(5);
    }
}