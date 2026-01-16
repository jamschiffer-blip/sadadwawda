package org.example;

public class BMIRechner {
    public BMIRechner()
    {

    }

    public double calculateBMI(double weightInKG, double heightInCM)
    {
        return(10000 * weightInKG) / (heightInCM * heightInCM);
    }
    public String calculateBMIRecommendation(double BMI){
        if(BMI<19) return "Sie sollten sich kalorienreicher ernähren";
        if(21<=BMI && BMI<=24) return "Sie sind im Rahmen von Empfehlungen";
        if(BMI>24) return "Sie sollen öfter ins Fitnessstudio";
        return "Fehlerhafte Eingabe";
    }
}
