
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
    public void testCalculateBMI_1() {
        double heightInCM = 183;
        double weightInKG = 80;

        double bmiExpected = 23;
        double bmiCalculated = myBmiCalculator.calculateBMI(weightInKG, heightInCM);

        assertEquals(bmiExpected, bmiCalculated,0.05);
    }
}


