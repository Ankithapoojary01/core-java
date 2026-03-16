class Pepper {
    String type;
    String color;
    double weight;
    double pricePerKg;
    String origin;
    int spiceLevel;
    boolean organic;
    String form;
    int stock;
    String brand;
    boolean isGround;
    double moistureContent;
    String packagingType;
    int shelfLifeMonths;
    String grade;
    boolean exportQuality;
    int quantityAvailable;
    String aroma;
    double purity;
    double rating;

    Pepper(String type, String color, double weight, double pricePerKg, String origin,int spiceLevel, boolean organic, String form, int stock, String brand,boolean isGround, double moistureContent, String packagingType,int shelfLifeMonths, String grade, boolean exportQuality,int quantityAvailable, String aroma, double purity, double rating) {

        this.type = type;
        this.color = color;
        this.weight = weight;
        this.pricePerKg = pricePerKg;
        this.origin = origin;
        this.spiceLevel = spiceLevel;
        this.organic = organic;
        this.form = form;
        this.stock = stock;
        this.brand = brand;
        this.isGround = isGround;
        this.moistureContent = moistureContent;
        this.packagingType = packagingType;
        this.shelfLifeMonths = shelfLifeMonths;
        this.grade = grade;
        this.exportQuality = exportQuality;
        this.quantityAvailable = quantityAvailable;
        this.aroma = aroma;
        this.purity = purity;
        this.rating = rating;
    }

    void display() {
        System.out.println("Type: " + type);
        System.out.println("Color: " + color);
        System.out.println("Weight: " + weight);
        System.out.println("Price per Kg: " + pricePerKg);
        System.out.println("Origin: " + origin);
        System.out.println("Spice Level: " + spiceLevel);
        System.out.println("Organic: " + organic);
        System.out.println("Form: " + form);
        System.out.println("Stock: " + stock);
        System.out.println("Brand: " + brand);
        System.out.println("Ground: " + isGround);
        System.out.println("Moisture: " + moistureContent);
        System.out.println("Packaging: " + packagingType);
        System.out.println("Shelf Life: " + shelfLifeMonths);
        System.out.println("Grade: " + grade);
        System.out.println("Export Quality: " + exportQuality);
        System.out.println("Quantity Available: " + quantityAvailable);
        System.out.println("Aroma: " + aroma);
        System.out.println("Purity: " + purity);
        System.out.println("Rating: " + rating);

    }
}