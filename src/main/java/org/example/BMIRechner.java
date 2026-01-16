package org.example;

public class BMIRechner {
    public BMIRechner()
    {

    }

    public double calculateBMI(double weightInKG, double heightInCM)
    {
        return(10000 * weightInKG) / (heightInCM * heightInCM);
    }
}
