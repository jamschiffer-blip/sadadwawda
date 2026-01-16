
import org.example.BMIRechner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestBMIRechner {

    private BMIRechner myBmiCalculator;

    @BeforeEach
    public void before() {
        myBmiCalculator = new BMIRechner();
    }

    @AfterEach
    public void after() {
        myBmiCalculator = null;
    }

    @Test
    public void testCalculateBMI_normalCase() {
        int heightInCM = 177;
        int weightInKG = 85;

        int bmiExpected = 27;
        int bmiCalculated = (int) myBmiCalculator.calculateBMI(weightInKG, heightInCM);

        assertEquals(bmiExpected, bmiCalculated);
    }

    @Test
    public void testCalculateBMI_negativeWeight_returns0() {
        int heightInCM = 177;
        int weightInKG = -5;

        int bmiExpected = 0;
        int bmiCalculated = (int) myBmiCalculator.calculateBMI(weightInKG, heightInCM);

        assertEquals(bmiExpected, bmiCalculated);
    }

    @Test
    public void testCalculateBMI_tooHighWeight_returns0() {
        int heightInCM = 177;
        int weightInKG = 233;

        int bmiExpected = 0;
        int bmiCalculated = (int) myBmiCalculator.calculateBMI(weightInKG, heightInCM);

        assertEquals(bmiExpected, bmiCalculated);
    }

    @Test
    public void testCalculateBMI_tooSmallHeight_returns0() {
        int heightInCM = 78;
        int weightInKG = 85;

        int bmiExpected = 0;
        int bmiCalculated = (int) myBmiCalculator.calculateBMI(weightInKG, heightInCM);

        assertEquals(bmiExpected, bmiCalculated);
    }

    @Test
    public void testCalculateBMI_tooLargeHeight_returns0() {
        int heightInCM = 820;
        int weightInKG = 85;

        int bmiExpected = 0;
        int bmiCalculated = (int) myBmiCalculator.calculateBMI(weightInKG, heightInCM);

        assertEquals(bmiExpected, bmiCalculated);
    }
}



