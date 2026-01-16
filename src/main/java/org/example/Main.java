import org.example.BMIRechner;
import org.example.NotAllowedHeightException;
import org.example.NotAllowedWeightException;

public static void main(String[] args) {
    double heightInCM = 183;double weightInKG = 80;
    BMIRechner bmi = new BMIRechner();
        bmi.calculateBMI(weightInKG, heightInCM);

    System.out.printf("""
            Input height in centimeters: %s
            Input weight in kilogram: %s
            The Body Mass Index (BMI) is %s kg/m2
            """, heightInCM, weightInKG, bmi);
}
