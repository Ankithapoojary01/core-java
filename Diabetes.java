class Diabetes {
    String patientName;
    int age;
    String gender;
    double weightKg;
    double heightCm;
    double fastingGlucose;
    double postMealGlucose;
    double hba1c;
    String diabetesType; 
    boolean insulinRequired;
    String medication;
    double bloodPressureSystolic;
    double bloodPressureDiastolic;
    double cholesterol;
    boolean smoker;
    boolean alcoholUser;
    String dietPlan;
    String exercisePlan;
    double riskScore;
    int followUpMonths;

    Diabetes(String patientName, int age, String gender, double weightKg, double heightCm,double fastingGlucose, double postMealGlucose, double hba1c, String diabetesType,boolean insulinRequired, String medication, double bloodPressureSystolic,double bloodPressureDiastolic, double cholesterol, boolean smoker, boolean alcoholUser,String dietPlan, String exercisePlan, double riskScore, int followUpMonths) {

        this.patientName = patientName;
        this.age = age;
        this.gender = gender;
        this.weightKg = weightKg;
        this.heightCm = heightCm;
        this.fastingGlucose = fastingGlucose;
        this.postMealGlucose = postMealGlucose;
        this.hba1c = hba1c;
        this.diabetesType = diabetesType;
        this.insulinRequired = insulinRequired;
        this.medication = medication;
        this.bloodPressureSystolic = bloodPressureSystolic;
        this.bloodPressureDiastolic = bloodPressureDiastolic;
        this.cholesterol = cholesterol;
        this.smoker = smoker;
        this.alcoholUser = alcoholUser;
        this.dietPlan = dietPlan;
        this.exercisePlan = exercisePlan;
        this.riskScore = riskScore;
        this.followUpMonths = followUpMonths;
    }

    void display() {
        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Weight (kg): " + weightKg);
        System.out.println("Height (cm): " + heightCm);
        System.out.println("Fasting Glucose: " + fastingGlucose);
        System.out.println("Post-Meal Glucose: " + postMealGlucose);
        System.out.println("HbA1c: " + hba1c);
        System.out.println("Diabetes Type: " + diabetesType);
        System.out.println("Insulin Required: " + insulinRequired);
        System.out.println("Medication: " + medication);
        System.out.println("Blood Pressure (Systolic): " + bloodPressureSystolic);
        System.out.println("Blood Pressure (Diastolic): " + bloodPressureDiastolic);
        System.out.println("Cholesterol: " + cholesterol);
        System.out.println("Smoker: " + smoker);
        System.out.println("Alcohol User: " + alcoholUser);
        System.out.println("Diet Plan: " + dietPlan);
        System.out.println("Exercise Plan: " + exercisePlan);
        System.out.println("Risk Score: " + riskScore);
        System.out.println("Follow-Up (Months): " + followUpMonths);

    }
}