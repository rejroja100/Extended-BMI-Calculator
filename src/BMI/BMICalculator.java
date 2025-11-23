package BMI;

public class BMICalculator {
    protected static double height;
    protected static double weight;
    int age;

    public BMICalculator(double height, double weight, int age) {
        BMICalculator.height = height;
        BMICalculator.weight = weight;
        this.age = age;
    }

    protected static double BMI(){
        double temp = (height*12) / 39.37;

        return weight / (temp*temp);
    }


//    void Display(){
//        System.out.printf("BMI = %.2f%n", BMI());
//    }
}
