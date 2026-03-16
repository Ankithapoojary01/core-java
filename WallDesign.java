class WallDesign {
    String type;
    String designStyle;
    double rollWidth;
    double rollHeight;
    int totalRolls;
    String shadeCode;
    boolean waterproof;
    double costPerUnit;
    String surfaceType;
    int lifeSpan;
    String company;
    boolean glueIncluded;
    double thicknessLevel;
    String usageArea;
    int repeatSize;
    String madeIn;
    boolean sustainable;
    int availableStock;
    String coating;
    double mass;

    WallDesign(String type, String designStyle, double rollWidth, double rollHeight, int totalRolls,String shadeCode, boolean waterproof, double costPerUnit, String surfaceType,int lifeSpan, String company, boolean glueIncluded, double thicknessLevel,String usageArea, int repeatSize, String madeIn, boolean sustainable,int availableStock, String coating, double mass) {

        this.type = type;
        this.designStyle = designStyle;
        this.rollWidth = rollWidth;
        this.rollHeight = rollHeight;
        this.totalRolls = totalRolls;
        this.shadeCode = shadeCode;
        this.waterproof = waterproof;
        this.costPerUnit = costPerUnit;
        this.surfaceType = surfaceType;
        this.lifeSpan = lifeSpan;
        this.company = company;
        this.glueIncluded = glueIncluded;
        this.thicknessLevel = thicknessLevel;
        this.usageArea = usageArea;
        this.repeatSize = repeatSize;
        this.madeIn = madeIn;
        this.sustainable = sustainable;
        this.availableStock = availableStock;
        this.coating = coating;
        this.mass = mass;
    }

    void showDetails() {
        System.out.println("Type: " + type);
        System.out.println("Design: " + designStyle);
        System.out.println("Width: " + rollWidth);
        System.out.println("Height: " + rollHeight);
        System.out.println("Total Rolls: " + totalRolls);
        System.out.println("Shade Code: " + shadeCode);
        System.out.println("Waterproof: " + waterproof);
        System.out.println("Cost per Unit: " + costPerUnit);
        System.out.println("Surface: " + surfaceType);
        System.out.println("Life Span: " + lifeSpan);
        System.out.println("Company: " + company);
        System.out.println("Glue Included: " + glueIncluded);
        System.out.println("Thickness: " + thicknessLevel);
        System.out.println("Usage Area: " + usageArea);
        System.out.println("Repeat Size: " + repeatSize);
        System.out.println("Made In: " + madeIn);
        System.out.println("Sustainable: " + sustainable);
        System.out.println("Available Stock: " + availableStock);
        System.out.println("Coating: " + coating);
        System.out.println("Mass: " + mass);

    }
}
