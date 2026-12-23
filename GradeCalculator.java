import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter your CA marks: ");
        double ca = input.nextDouble();

        System.out.print("Enter your UE marks: ");
        double ue = input.nextDouble();

        if (ca < 0 || ca > 40) {
            System.out.println("CA marks must be between 0 and 40");
            return;
        }
        if (ue < 0 || ue > 60) {
            System.out.println("UE marks must be between 0 and 60");
            return;
        }

        double total = ca + ue;
        String grade;

        if (total >= 70) {
            grade = "A";
        } else if (total >= 60) {
            grade = "B+";
        } else if (total >= 50) {
            grade = "B";
        } else if (total >= 40) {
            grade = "C";
        } else {
            grade = "F";
        }

        String status = total >= 40 ? "PASS" : "FAIL";

        System.out.printf("Name: %s%n", name);
        System.out.printf("CA: %.1f  EXAM: %.1f%n", ca, ue);
        System.out.printf("Total: %.1f%n", total);
        System.out.println("Grade: " + grade);
        System.out.println("Status: " + status);
    }
}