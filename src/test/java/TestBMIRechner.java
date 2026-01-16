
import org.example.BMIRechner;
import  org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class TestBMIRechner {

    private BMIRechner myBmiCalculator;

    @Before
    public void before() {
        myBmiCalculator = new BMIRechner();
    }

    @After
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


