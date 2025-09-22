import java.util.Scanner;

public class MaxInArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Массив элементтерін енгізіңіз (бос орын арқылы): ");
        String[] parts = input.nextLine().split(" ");
        int[] arr = new int[parts.length];

        for (int i = 0; i < parts.length; i++) {
            arr[i] = Integer.parseInt(parts[i]);
        }

        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Максимум элемент: " + max);

        input.close();
    }
}
