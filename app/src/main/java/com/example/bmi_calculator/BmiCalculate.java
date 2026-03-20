package com.example.bmi_calculator;

public class BmiCalculate {

    public static float calculateBMI(String gender, int age, double weight, int height) {
        if (height <= 0 || weight <= 0) {
            return 0f;
        }

        double heightMeters = height / 100.0;
        double bmiDouble = weight / (heightMeters * heightMeters);
        float bmi = (float) bmiDouble;

        // Zaokrúhlenie na 1 desatinné miesto
        bmi = Math.round(bmi * 10f) / 10f;
        return bmi;
    }

    public static String getBMICategoryKey(float bmi) {
        if (bmi < 18.5) {
            return "underweight";
        } else if (bmi < 25) {
            return "normal";
        } else if (bmi < 30) {
            return "overweight";
        } else {
            return "obese";
        }
    }




    public static String getUrlForCategoryKey(String categoryKey) {
        switch (categoryKey) {
            case "underweight":
                return "https://www.wikihow.com/Gain-Weight-if-You-Are-Underweight";
            case "normal":
                return "https://www.wikihow.com/Live-a-Healthy-Lifestyle";
            case "overweight":
                return "https://www.webmd.com/obesity/ss/slideshow-obesity-weight-loss-tips";
            case "obese":
                return "https://www.justaveragejen.com/obese-exercise-beginners.html";
            default:
                return "https://www.example.com/bmi-tips";
        }
    }

}