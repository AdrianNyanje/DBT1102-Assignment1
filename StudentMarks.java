import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter student's mark:");
        double marks = input.nextDouble();
        System.out.println("This student's mark is: " + marks);
    }
}