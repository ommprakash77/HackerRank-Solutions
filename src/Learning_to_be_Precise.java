class Learning_to_be_Precise {
    public static void main(String[] args) {

        Learning_to_be_Precise obj = new Learning_to_be_Precise();
        float a = 5.0f;
        float b = 2.0f;
        obj.precise(a, b);
    }

    public void precise(float a, float b) {
        System.out.printf("%.3f%n", a / b);
    }
}