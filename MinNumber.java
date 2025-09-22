import java.util.Scanner;

public class MinNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Екі санды енгізу
        System.out.print("Бірінші санды енгізіңіз: ");
        int a = input.nextInt();

        System.out.print("Екінші санды енгізіңіз: ");
        int b = input.nextInt();

        // if арқылы кішісін табу
        if (a < b) {
            System.out.println("Кіші сан: " + a);
        } else if (b < a) {
            System.out.println("Кіші сан: " + b);
        } else {
            System.out.println("Екі сан тең.");
        }

        input.close();
    }
}
