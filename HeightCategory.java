import java.util.Scanner;
public class HeightCategory {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter feet: ");
        int feet = input.nextInt();
        System.out.print("Enter inches: ");
        int inches = input.nextInt();
        int totalInches = (feet * 12) + inches;
        if (totalInches >= 72) {
            System.out.println("Tall");
        }
        else if (totalInches >= 67) {
            System.out.println("Average");
        }
        else {
            System.out.println("Short");
        }
    }
}