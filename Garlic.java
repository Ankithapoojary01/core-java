class Garlic {
    String type;
    String color;
    double weight;
    double pricePerKg;
    String origin;
    int clovesPerBulb;
    boolean organic;
    String form;
    int stock;
    String brand;
    boolean peeled;
    double moistureContent;
    String packagingType;
    int shelfLifeDays;
    String grade;
    boolean exportQuality;
    int quantityAvailable;
    String aroma;
    double purity;
    double rating;

    Garlic(String type, String color, double weight, double pricePerKg, String origin,int clovesPerBulb, boolean organic, String form, int stock, String brand,boolean peeled, double moistureContent, String packagingType,int shelfLifeDays, String grade, boolean exportQuality,int quantityAvailable, String aroma, double purity, double rating) {

        this.type = type;
        this.color = color;
        this.weight = weight;
        this.pricePerKg = pricePerKg;
        this.origin = origin;
        this.clovesPerBulb = clovesPerBulb;
        this.organic = organic;
        this.form = form;
        this.stock = stock;
        this.brand = brand;
        this.peeled = peeled;
        this.moistureContent = moistureContent;
        this.packagingType = packagingType;
        this.shelfLifeDays = shelfLifeDays;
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
        System.out.println("Cloves per Bulb: " + clovesPerBulb);
        System.out.println("Organic: " + organic);
        System.out.println("Form: " + form);
        System.out.println("Stock: " + stock);
        System.out.println("Brand: " + brand);
        System.out.println("Peeled: " + peeled);
        System.out.println("Moisture: " + moistureContent);
        System.out.println("Packaging: " + packagingType);
        System.out.println("Shelf Life (Days): " + shelfLifeDays);
        System.out.println("Grade: " + grade);
        System.out.println("Export Quality: " + exportQuality);
        System.out.println("Quantity Available: " + quantityAvailable);
        System.out.println("Aroma: " + aroma);
        System.out.println("Purity: " + purity);
        System.out.println("Rating: " + rating);

    }
}