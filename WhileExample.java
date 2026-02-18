import java.util.Scanner;

public class WhileExample {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        if (input.hasNextInt()) {
            int number = input.nextInt();
            if (number < 1) {
                System.out.println("Please enter a number 1 or greater.");
            } else {
                int counter = 1;
                while (counter <= number) {
                    System.out.println(counter);
                    counter++;
                }
            }
        } else {
            System.out.println("Invalid input. Please enter a whole number.");
        }
    }
}