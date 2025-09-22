import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Сан енгізіңіз: ");
        int number = input.nextInt();

        if (number % 2 == 0) {
            System.out.println("Бұл сан жұп.");
        } else {
            System.out.println("Бұл сан тақ.");
        }

        input.close();
    }
}
