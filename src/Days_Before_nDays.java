
public class Days_Before_nDays {
    public int nthDay(int d, int n) {

        int result = n % 7;
        int ans = (d - result + 7) % 7;
        return ans;
    }

    public static void main(String[] args) {

        Days_Before_nDays obj = new Days_Before_nDays();
        int d = 2;
        int n = 19;
        System.out.println(obj.nthDay(d, n));
    }
}
