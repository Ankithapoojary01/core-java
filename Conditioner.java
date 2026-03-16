class Conditioner {
    String brand;
    String type; 
    double volumeMl;
    double price;
    String scent;
    boolean sulfateFree;
    boolean parabenFree;
    String hairType; 
    String color;
    double phValue;
    boolean vegan;
    int stockQuantity;
    String originCountry;
    int shelfLifeMonths;
    String packagingType;
    double rating;
    boolean crueltyFree;
    boolean conditionerIncluded; 
    String mainIngredient;
    String usageFrequency;

    Conditioner(String brand, String type, double volumeMl, double price, String scent,boolean sulfateFree, boolean parabenFree, String hairType, String color,double phValue, boolean vegan, int stockQuantity, String originCountry,int shelfLifeMonths, String packagingType, double rating, boolean crueltyFree,boolean conditionerIncluded, String mainIngredient, String usageFrequency) {

        this.brand = brand;
        this.type = type;
        this.volumeMl = volumeMl;
        this.price = price;
        this.scent = scent;
        this.sulfateFree = sulfateFree;
        this.parabenFree = parabenFree;
        this.hairType = hairType;
        this.color = color;
        this.phValue = phValue;
        this.vegan = vegan;
        this.stockQuantity = stockQuantity;
        this.originCountry = originCountry;
        this.shelfLifeMonths = shelfLifeMonths;
        this.packagingType = packagingType;
        this.rating = rating;
        this.crueltyFree = crueltyFree;
        this.conditionerIncluded = conditionerIncluded;
        this.mainIngredient = mainIngredient;
        this.usageFrequency = usageFrequency;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Type: " + type);
        System.out.println("Volume (ml): " + volumeMl);
        System.out.println("Price: " + price);
        System.out.println("Scent: " + scent);
        System.out.println("Sulfate Free: " + sulfateFree);
        System.out.println("Paraben Free: " + parabenFree);
        System.out.println("Hair Type: " + hairType);
        System.out.println("Color: " + color);
        System.out.println("pH Value: " + phValue);
        System.out.println("Vegan: " + vegan);
        System.out.println("Stock Quantity: " + stockQuantity);
        System.out.println("Origin Country: " + originCountry);
        System.out.println("Shelf Life (Months): " + shelfLifeMonths);
        System.out.println("Packaging Type: " + packagingType);
        System.out.println("Rating: " + rating);
        System.out.println("Cruelty Free: " + crueltyFree);
        System.out.println("Conditioner Included: " + conditionerIncluded);
        System.out.println("Main Ingredient: " + mainIngredient);
        System.out.println("Usage Frequency: " + usageFrequency);

    }
}