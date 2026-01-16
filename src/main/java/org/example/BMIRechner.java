package org.example;

public class BMIRechner {
    public BMIRechner()
    {

    }

    public int calculateBMI(int weightInKG, int heightInCM)
    {
        return(10000 * weightInKG) / (heightInCM * heightInCM);
    }
}
