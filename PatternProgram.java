import java.util.Scanner;

public class PatternProgram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");

        if (input.hasNextInt()) {
            int number = input.nextInt();

            for (int i = number; i >= 1; i--) {
                for (int j = i; j >= 1; j--) {
                    System.out.print(j);
                }
                System.out.println();
            }
        } else {
            System.out.println("Invalid input. Please enter a whole number.");
        }

        input.close();
    }
}