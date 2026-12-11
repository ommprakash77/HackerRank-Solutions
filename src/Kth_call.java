public class Kth_call {

        static int count = 0;
        void utility() {
            count++;
            System.out.print(count + " ");
        }

        public static void main(String[] args) {

            Kth_call obj = new Kth_call();
            obj.utility();
            obj.utility();
            obj.utility();
            obj.utility();
            obj.utility();
        }
    }

