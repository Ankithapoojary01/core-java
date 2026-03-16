class Dumbbell {
    String brand;
    double weightKg;
    String material;
    double lengthCm;
    double diameterCm;
    String color;
    boolean adjustable;
    int maxWeightKg;
    boolean rubberCoated;
    String type; 
    double price;
    int stockQuantity;
    String gripType;
    boolean ecoFriendly;
    String originCountry;
    int warrantyYears;
    double rating;
    boolean indoorUse;
    String packagingType;
    int quantitySold;

    Dumbbell(String brand, double weightKg, String material, double lengthCm,double diameterCm, String color, boolean adjustable, int maxWeightKg,boolean rubberCoated, String type, double price, int stockQuantity,String gripType, boolean ecoFriendly, String originCountry, int warrantyYears,double rating, boolean indoorUse, String packagingType, int quantitySold) {

        this.brand = brand;
        this.weightKg = weightKg;
        this.material = material;
        this.lengthCm = lengthCm;
        this.diameterCm = diameterCm;
        this.color = color;
        this.adjustable = adjustable;
        this.maxWeightKg = maxWeightKg;
        this.rubberCoated = rubberCoated;
        this.type = type;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.gripType = gripType;
        this.ecoFriendly = ecoFriendly;
        this.originCountry = originCountry;
        this.warrantyYears = warrantyYears;
        this.rating = rating;
        this.indoorUse = indoorUse;
        this.packagingType = packagingType;
        this.quantitySold = quantitySold;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Weight (kg): " + weightKg);
        System.out.println("Material: " + material);
        System.out.println("Length (cm): " + lengthCm);
        System.out.println("Diameter (cm): " + diameterCm);
        System.out.println("Color: " + color);
        System.out.println("Adjustable: " + adjustable);
        System.out.println("Max Weight (kg): " + maxWeightKg);
        System.out.println("Rubber Coated: " + rubberCoated);
        System.out.println("Type: " + type);
        System.out.println("Price: " + price);
        System.out.println("Stock Quantity: " + stockQuantity);
        System.out.println("Grip Type: " + gripType);
        System.out.println("Eco Friendly: " + ecoFriendly);
        System.out.println("Origin Country: " + originCountry);
        System.out.println("Warranty (Years): " + warrantyYears);
        System.out.println("Rating: " + rating);
        System.out.println("Indoor Use: " + indoorUse);
        System.out.println("Packaging Type: " + packagingType);
        System.out.println("Quantity Sold: " + quantitySold);

    }
}