import java.util.Scanner;

public class BMI {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);


        System.out.print("Enter the weight (kg) of your body: ");
        double weight = input.nextDouble();

        System.out.print("Enter the height (m) of your body: ");
        double height = input.nextDouble();

         double bmi = weight / (height * height);   

        if (weight <= 0 || height <= 0 ) {
            System.out.println("Invalid input!");
        } else if (bmi < 18.0) {
            System.out.println("category: underweight");
        } else if (bmi < 25.0 ) {
            System.out.println("Category: Normal");
        } else if (bmi < 30) {
            System.out.println("category: Overweight");
        } else if (bmi >30) {
            System.out.println("Category: Obese");
        } else {
        System.out.printf(" Your BMI is %.2f%n ",bmi);
        }

        input.close();
    }
    
}
