import java.util.Scanner;

public class VowelCount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Жол енгізіңіз: ");
        String text = input.nextLine().toLowerCase();

        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if ("aeiouауоыиэяюёе".indexOf(ch) != -1) {
                count++;
            }
        }

        System.out.println("Дауысты әріптердің саны: " + count);

        input.close();
    }
}
