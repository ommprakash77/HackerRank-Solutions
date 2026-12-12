public class Mean_or_Average_of_Array {
        public static int findMean(int[] arr) {

            int sum = 0;
            for (int i = 0; i < arr.length; i++) {
                sum += arr[i];
            }
            int average = sum / arr.length;
            return average;
        }

        public static void main(String[] args) {

            int[] arr = {10, 20, 30, 40, 50};
            int result = findMean(arr);
            System.out.println("Average = " + result);
        }
    }

