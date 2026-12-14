public class Data_Types {
    public static void main(String[] args) {

        int a;
        float b;
        double c;
        long d;

        if (Integer.TYPE.equals(int.class) &&
                Float.TYPE.equals(float.class) &&
                Double.TYPE.equals(double.class) &&
                Long.TYPE.equals(long.class)) {

            System.out.println("verified");
        }
    }
}