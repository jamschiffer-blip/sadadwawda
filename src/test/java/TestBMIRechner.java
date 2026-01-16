
import org.example.BMIRechner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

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


    @ParameterizedTest
    @CsvSource({
            "177,85,27",
            "177,-5,0",
            "177,233,0",
            "78,85,0",
            "820,85,0"
    })
    void testCalculateBMI(int heightInCM, int weightInKG, int bmiExpected) {
        int bmiCalculated = (int) myBmiCalculator.calculateBMI(weightInKG, heightInCM);
        assertEquals(bmiExpected, bmiCalculated);
    }

}



