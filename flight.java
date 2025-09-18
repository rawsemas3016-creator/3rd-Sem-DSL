import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int[] flights = {301, 445, 112, 733, 619, 718, 231};
        int n = flights.length;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter flight number to search: ");
        int key = sc.nextInt();

        boolean found = false;
        int pos = -1;

        for (int i = 0; i < n; i++) {
            if (flights[i] == key) {
                found = true;
                pos = i;
                break;
            }
        }

        if (found) {
            System.out.println("Flight " + key + " found at position " + (pos + 1));
        } else {
            System.out.println("Flight " + key + " not found.");
        }

        sc.close();
  }
}