import java.util.Scanner;

public class LoginSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int correctStudentNumber = 123456;
        String correctPassword = "java123";

        boolean authenticated = false;

        do {
            System.out.print("Enter student number: ");
            if (input.hasNextInt()) {
                int studentNumber = input.nextInt();

                System.out.print("Enter password: ");
                String password = input.next();

                if (studentNumber == correctStudentNumber && password.equals(correctPassword)) {
                    System.out.println("Access Granted");
                    authenticated = true;
                } else {
                    System.out.println("Incorrect details. Try again.");
                }
            } else {
                System.out.println("Invalid student number format. Try again.");
                input.next();
            }
        } while (!authenticated);

        input.close();
    }
}