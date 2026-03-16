class Lotion {
    String brand;
    String type; 
    double volumeMl;
    double price;
    String scent;
    boolean parabenFree;
    boolean sulfateFree;
    boolean vegan;
    String skinType; 
    String color;
    double phValue;
    int stockQuantity;
    String originCountry;
    int shelfLifeMonths;
    String packagingType;
    double rating;
    boolean crueltyFree;
    boolean fragranceFree;
    String mainIngredient;
    String usageFrequency;

    Lotion(String brand, String type, double volumeMl, double price, String scent,boolean parabenFree, boolean sulfateFree, boolean vegan, String skinType,String color, double phValue, int stockQuantity, String originCountry,int shelfLifeMonths, String packagingType, double rating, boolean crueltyFree,boolean fragranceFree, String mainIngredient, String usageFrequency) {

        this.brand = brand;
        this.type = type;
        this.volumeMl = volumeMl;
        this.price = price;
        this.scent = scent;
        this.parabenFree = parabenFree;
        this.sulfateFree = sulfateFree;
        this.vegan = vegan;
        this.skinType = skinType;
        this.color = color;
        this.phValue = phValue;
        this.stockQuantity = stockQuantity;
        this.originCountry = originCountry;
        this.shelfLifeMonths = shelfLifeMonths;
        this.packagingType = packagingType;
        this.rating = rating;
        this.crueltyFree = crueltyFree;
        this.fragranceFree = fragranceFree;
        this.mainIngredient = mainIngredient;
        this.usageFrequency = usageFrequency;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Type: " + type);
        System.out.println("Volume (ml): " + volumeMl);
        System.out.println("Price: " + price);
        System.out.println("Scent: " + scent);
        System.out.println("Paraben Free: " + parabenFree);
        System.out.println("Sulfate Free: " + sulfateFree);
        System.out.println("Vegan: " + vegan);
        System.out.println("Skin Type: " + skinType);
        System.out.println("Color: " + color);
        System.out.println("pH Value: " + phValue);
        System.out.println("Stock Quantity: " + stockQuantity);
        System.out.println("Origin Country: " + originCountry);
        System.out.println("Shelf Life (Months): " + shelfLifeMonths);
        System.out.println("Packaging Type: " + packagingType);
        System.out.println("Rating: " + rating);
        System.out.println("Cruelty Free: " + crueltyFree);
        System.out.println("Fragrance Free: " + fragranceFree);
        System.out.println("Main Ingredient: " + mainIngredient);
        System.out.println("Usage Frequency: " + usageFrequency);

    }
}