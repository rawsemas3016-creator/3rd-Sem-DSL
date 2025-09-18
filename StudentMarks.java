public class Main {
    public static void main(String[] args) {
        int[] arr = {78, 93, 62, 15, 81, 94, 71, 89};
        int n = arr.length;


        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }


        int bottomSum = arr[0] + arr[1] + arr[2];
         System.out.println("Top 3 values: " + arr[n - 1] + ", " + arr[n - 2] + ", " + arr[n - 3]);
        float bottomAvg = bottomSum / 3;
         System.out.println("Average of Top 3 values : " + bottomAvg);

        int topSum = arr[n - 1] + arr[n - 2] + arr[n - 3];
         System.out.println("Bottom 3 values: " + arr[0] + ", " + arr[1] + ", " + arr[2]);
        float topAvg = topSum / 3;
         System.out.println("Average of bottom 3 values : " + topAvg);

       float diff = topAvg - bottomAvg;
        System.out.println("Difference between averages: " +diff);
}
}