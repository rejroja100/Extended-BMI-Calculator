package BMI;


public class Condition {

    private BMICalculator calculator;

    public Condition(BMICalculator calculator) {
        this.calculator = calculator;
    }

    public void CheckBMI() {

        double result = BMICalculator.BMI();

        if (result > 0) {
            System.out.printf("Your BMI is : %.2f%n", result);
            double lowestWeight = 18.6 * Math.pow(((BMICalculator.height * 12) / 39.37), 2);
            double highestWeight = 24.9 * Math.pow(((BMICalculator.height * 12) / 39.37), 2);
            int pp = (int) Math.ceil((lowestWeight + highestWeight) / 2);
            System.out.println();

            System.out.printf("Your Lowest weight should be: %.2f kg.%n", lowestWeight);
            System.out.printf("Your Highest weight should be: %.2f kg.%n", highestWeight);
            System.out.printf("The best weight for you is around %d kg.%n", pp);
            System.out.println();


            if (result < 18.5) {
                System.out.println("Status : You are underweight. You need to improve your body, health and weight");
                System.out.println("Suggestion : Eat more and more, to light Exercise.");
            } else if (result >= 18.5 && result < 24.9) {
                System.out.println("Status: You have a normal and healthy weight.");
                System.out.println("Suggestion: Maintain your weight with balanced diet and regular exercise.");
            } else if (result >= 25 && result < 29.9) {
                System.out.println("Status: You are overweight.");
                System.out.println("Suggestion: Exercise more and reduce intake of fatty/sugary food.");
            } else if (result >= 30) {
                System.out.println("Status: You are obese.");
                System.out.println("Suggestion: Consult a doctor or dietitian and follow a strict diet and exercise plan.");
            } else {
                System.out.println("Invalid BMI value.");
                return;
            }


        } else {
            System.out.println("Invalid inputs. Place correct inputs");
        }
    }
}
