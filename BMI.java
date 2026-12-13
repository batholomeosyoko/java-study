import java.util.Scanner;

public class BMI {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);


        System.out.print("Enter the weight (kg) of your body: ");
        Double weight = input.nextDouble();

        System.out.print("Enter the height (m) of your body: ");
        Double height = input.nextDouble();

        double bmi= weight / (height * height);

        System.out.printf(" Your BMI is %.2f%n ",bmi);

        input.close();
    }
    
}
