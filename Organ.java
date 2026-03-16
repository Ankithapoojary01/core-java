class Organ {
    String name;
    String type; 
    String system;
    double weightGrams;
    double lengthCm;
    double widthCm;
    double thicknessCm;
    String color;
    boolean paired; 
    boolean transplantable;
    int cellCountMillions;
    boolean regenerativeCapacity;
    double oxygenConsumptionMlPerMin;
    double bloodFlowMlPerMin;
    String functionDescription;
    int averageLifespanYears;
    boolean diseaseProne;
    String originSpecies;
    boolean essential; 
    double rating; 

    Organ(String name, String type, String system, double weightGrams, double lengthCm, double widthCm,double thicknessCm, String color, boolean paired, boolean transplantable, int cellCountMillions,boolean regenerativeCapacity, double oxygenConsumptionMlPerMin, double bloodFlowMlPerMin,String functionDescription, int averageLifespanYears, boolean diseaseProne, String originSpecies,boolean essential, double rating) {

        this.name = name;
        this.type = type;
        this.system = system;
        this.weightGrams = weightGrams;
        this.lengthCm = lengthCm;
        this.widthCm = widthCm;
        this.thicknessCm = thicknessCm;
        this.color = color;
        this.paired = paired;
        this.transplantable = transplantable;
        this.cellCountMillions = cellCountMillions;
        this.regenerativeCapacity = regenerativeCapacity;
        this.oxygenConsumptionMlPerMin = oxygenConsumptionMlPerMin;
        this.bloodFlowMlPerMin = bloodFlowMlPerMin;
        this.functionDescription = functionDescription;
        this.averageLifespanYears = averageLifespanYears;
        this.diseaseProne = diseaseProne;
        this.originSpecies = originSpecies;
        this.essential = essential;
        this.rating = rating;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Type: " + type);
        System.out.println("System: " + system);
        System.out.println("Weight (grams): " + weightGrams);
        System.out.println("Length (cm): " + lengthCm);
        System.out.println("Width (cm): " + widthCm);
        System.out.println("Thickness (cm): " + thicknessCm);
        System.out.println("Color: " + color);
        System.out.println("Paired: " + paired);
        System.out.println("Transplantable: " + transplantable);
        System.out.println("Cell Count (Millions): " + cellCountMillions);
        System.out.println("Regenerative Capacity: " + regenerativeCapacity);
        System.out.println("Oxygen Consumption (ml/min): " + oxygenConsumptionMlPerMin);
        System.out.println("Blood Flow (ml/min): " + bloodFlowMlPerMin);
        System.out.println("Function: " + functionDescription);
        System.out.println("Average Lifespan (Years): " + averageLifespanYears);
        System.out.println("Disease Prone: " + diseaseProne);
        System.out.println("Origin Species: " + originSpecies);
        System.out.println("Essential: " + essential);
        System.out.println("Rating: " + rating);

    }
}