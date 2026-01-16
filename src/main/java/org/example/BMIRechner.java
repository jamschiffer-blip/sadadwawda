package org.example;

public class BMIRechner {
    double UntereGrenzeGewicht=30;
    double ObereGrenzeGewicht=201;
    double UntereGrenzeGroesse = 100;
    double ObereGrenzeGroesse=251;
    public BMIRechner()
    {

    }

    public double calculateBMI(double weightInKG, double heightInCM)
    {
        if(weightInKG<=UntereGrenzeGewicht||weightInKG>=ObereGrenzeGewicht||heightInCM<=UntereGrenzeGroesse||heightInCM>=ObereGrenzeGroesse) return 0;
        return(10000 * weightInKG) / (heightInCM * heightInCM);
    }
    public String calculateBMIRecommendation(double BMI){
        if(BMI<19) return "Sie sollten sich kalorienreicher ernähren";
        if(21<=BMI && BMI<=24) return "Sie sind im Rahmen von Empfehlungen";
        if(BMI>24) return "Sie sollen öfter ins Fitnessstudio";
        return "Fehlerhafte Eingabe";
    }
}
