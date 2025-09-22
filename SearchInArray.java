import java.util.Scanner;

public class SearchInArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Массив элементтерін енгізіңіз (бос орын арқылы): ");
        String[] parts = input.nextLine().split(" ");
        int[] arr = new int[parts.length];

        for (int i = 0; i < parts.length; i++) {
            arr[i] = Integer.parseInt(parts[i]);
        }

        System.out.print("Іздейтін санды енгізіңіз: ");
        int x = input.nextInt();

        boolean found = false;
        for (int num : arr) {
            if (num == x) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println(x + " массивте бар.");
        } else {
            System.out.println(x + " массивте жоқ.");
        }

        input.close();
    }
}
