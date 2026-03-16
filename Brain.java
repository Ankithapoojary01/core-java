class Brain {
    String name;
    int ageYears;
    String gender;
    double weightKg;
    String dominantHand;
    double iqScore;
    boolean leftHemisphereDominant;
    boolean rightHemisphereDominant;
    int neuronsMillions;
    int glialCellsMillions;
    double oxygenConsumptionMlPerMin;
    double bloodFlowMlPerMin;
    String memoryType; 
    double learningCapacity; 
    boolean emotionalControl;
    boolean multitaskingAbility;
    String brainRegionFocus; 
    double neuroplasticity; 
    boolean sleepOptimized;
    String originCountry;

    Brain(String name, int ageYears, String gender, double weightKg, String dominantHand,double iqScore, boolean leftHemisphereDominant, boolean rightHemisphereDominant,int neuronsMillions, int glialCellsMillions, double oxygenConsumptionMlPerMin,double bloodFlowMlPerMin, String memoryType, double learningCapacity,boolean emotionalControl, boolean multitaskingAbility, String brainRegionFocus,double neuroplasticity, boolean sleepOptimized, String originCountry) {

        this.name = name;
        this.ageYears = ageYears;
        this.gender = gender;
        this.weightKg = weightKg;
        this.dominantHand = dominantHand;
        this.iqScore = iqScore;
        this.leftHemisphereDominant = leftHemisphereDominant;
        this.rightHemisphereDominant = rightHemisphereDominant;
        this.neuronsMillions = neuronsMillions;
        this.glialCellsMillions = glialCellsMillions;
        this.oxygenConsumptionMlPerMin = oxygenConsumptionMlPerMin;
        this.bloodFlowMlPerMin = bloodFlowMlPerMin;
        this.memoryType = memoryType;
        this.learningCapacity = learningCapacity;
        this.emotionalControl = emotionalControl;
        this.multitaskingAbility = multitaskingAbility;
        this.brainRegionFocus = brainRegionFocus;
        this.neuroplasticity = neuroplasticity;
        this.sleepOptimized = sleepOptimized;
        this.originCountry = originCountry;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age (Years): " + ageYears);
        System.out.println("Gender: " + gender);
        System.out.println("Weight (kg): " + weightKg);
        System.out.println("Dominant Hand: " + dominantHand);
        System.out.println("IQ Score: " + iqScore);
        System.out.println("Left Hemisphere Dominant: " + leftHemisphereDominant);
        System.out.println("Right Hemisphere Dominant: " + rightHemisphereDominant);
        System.out.println("Neurons (Millions): " + neuronsMillions);
        System.out.println("Glial Cells (Millions): " + glialCellsMillions);
        System.out.println("Oxygen Consumption (ml/min): " + oxygenConsumptionMlPerMin);
        System.out.println("Blood Flow (ml/min): " + bloodFlowMlPerMin);
        System.out.println("Memory Type: " + memoryType);
        System.out.println("Learning Capacity: " + learningCapacity);
        System.out.println("Emotional Control: " + emotionalControl);
        System.out.println("Multitasking Ability: " + multitaskingAbility);
        System.out.println("Brain Region Focus: " + brainRegionFocus);
        System.out.println("Neuroplasticity: " + neuroplasticity);
        System.out.println("Sleep Optimized: " + sleepOptimized);
        System.out.println("Origin Country: " + originCountry);

    }
}