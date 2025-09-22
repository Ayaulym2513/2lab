import java.util.Scanner;

public class SumArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Массив элементтерін енгізіңіз (бос орын арқылы): ");
        String[] parts = input.nextLine().split(" ");
        int[] arr = new int[parts.length];

        int sum = 0;
        for (int i = 0; i < parts.length; i++) {
            arr[i] = Integer.parseInt(parts[i]);
            sum += arr[i];
        }

        System.out.println("Массив элементтерінің қосындысы: " + sum);

        input.close();
    }
}
