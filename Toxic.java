class Toxic {
    String substanceName;
    String chemicalType;
    String color;
    double quantity;
    double toxicityLevel;
    String origin;
    boolean hazardous;
    String form;
    int storageTemp;
    String manufacturer;
    boolean flammable;
    double phValue;
    String containerType;
    int shelfLifeDays;
    String hazardGrade;
    boolean requiresLicense;
    int stockQuantity;
    String odor;
    double purity;
    double rating;

    Toxic(String substanceName, String chemicalType, String color, double quantity,double toxicityLevel, String origin, boolean hazardous, String form,int storageTemp, String manufacturer, boolean flammable, double phValue,String containerType, int shelfLifeDays, String hazardGrade,boolean requiresLicense, int stockQuantity, String odor,double purity, double rating) {

        this.substanceName = substanceName;
        this.chemicalType = chemicalType;
        this.color = color;
        this.quantity = quantity;
        this.toxicityLevel = toxicityLevel;
        this.origin = origin;
        this.hazardous = hazardous;
        this.form = form;
        this.storageTemp = storageTemp;
        this.manufacturer = manufacturer;
        this.flammable = flammable;
        this.phValue = phValue;
        this.containerType = containerType;
        this.shelfLifeDays = shelfLifeDays;
        this.hazardGrade = hazardGrade;
        this.requiresLicense = requiresLicense;
        this.stockQuantity = stockQuantity;
        this.odor = odor;
        this.purity = purity;
        this.rating = rating;
    }

    void display() {
        System.out.println("Substance Name: " + substanceName);
        System.out.println("Chemical Type: " + chemicalType);
        System.out.println("Color: " + color);
        System.out.println("Quantity: " + quantity);
        System.out.println("Toxicity Level: " + toxicityLevel);
        System.out.println("Origin: " + origin);
        System.out.println("Hazardous: " + hazardous);
        System.out.println("Form: " + form);
        System.out.println("Storage Temp: " + storageTemp);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Flammable: " + flammable);
        System.out.println("pH Value: " + phValue);
        System.out.println("Container Type: " + containerType);
        System.out.println("Shelf Life (Days): " + shelfLifeDays);
        System.out.println("Hazard Grade: " + hazardGrade);
        System.out.println("Requires License: " + requiresLicense);
        System.out.println("Stock Quantity: " + stockQuantity);
        System.out.println("Odor: " + odor);
        System.out.println("Purity: " + purity);
        System.out.println("Rating: " + rating);

    }
}