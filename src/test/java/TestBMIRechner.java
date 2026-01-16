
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
        int heightInCM = 183;
        int weightInKG = 80;

        int bmiExpected = 23;
        int bmiCalculated = myBmiCalculator.calculateBMI(weightInKG, heightInCM);

        assertEquals(bmiExpected, bmiCalculated);
    }
}


