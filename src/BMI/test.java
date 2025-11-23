package BMI;

import java.util.Scanner;

public class test {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double height, weight, age;

        System.out.print("Enter your height in feet : ");
        height = scanner.nextDouble();

        System.out.print("Enter your height in feet : ");
        weight = scanner.nextDouble();

        System.out.print("Enter your height in feet : ");
        age = scanner.nextDouble();
        System.out.println();

        BMICalculator B1 = new BMICalculator(height, weight, (int)age);
        Condition bmi = new Condition(B1);
        bmi.CheckBMI();
    }
}
