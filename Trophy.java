class Trophy {
    String name;
    String material;
    double height;
    double weight;
    String color;
    String type; // Medal, Cup, Plaque, etc.
    boolean engraved;
    double price;
    String brand;
    int stock;
    boolean customizable;
    String originCountry;
    double baseDiameter;
    String finish;
    int durabilityYears;
    String usage;
    boolean ecoFriendly;
    double rating;
    int quantitySold;
    String packagingType;

    Trophy(String name, String material, double height, double weight, String color,String type, boolean engraved, double price, String brand, int stock,boolean customizable, String originCountry, double baseDiameter, String finish,int durabilityYears, String usage, boolean ecoFriendly, double rating,int quantitySold, String packagingType) {

        this.name = name;
        this.material = material;
        this.height = height;
        this.weight = weight;
        this.color = color;
        this.type = type;
        this.engraved = engraved;
        this.price = price;
        this.brand = brand;
        this.stock = stock;
        this.customizable = customizable;
        this.originCountry = originCountry;
        this.baseDiameter = baseDiameter;
        this.finish = finish;
        this.durabilityYears = durabilityYears;
        this.usage = usage;
        this.ecoFriendly = ecoFriendly;
        this.rating = rating;
        this.quantitySold = quantitySold;
        this.packagingType = packagingType;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Material: " + material);
        System.out.println("Height: " + height);
        System.out.println("Weight: " + weight);
        System.out.println("Color: " + color);
        System.out.println("Type: " + type);
        System.out.println("Engraved: " + engraved);
        System.out.println("Price: " + price);
        System.out.println("Brand: " + brand);
        System.out.println("Stock: " + stock);
        System.out.println("Customizable: " + customizable);
        System.out.println("Origin Country: " + originCountry);
        System.out.println("Base Diameter: " + baseDiameter);
        System.out.println("Finish: " + finish);
        System.out.println("Durability (Years): " + durabilityYears);
        System.out.println("Usage: " + usage);
        System.out.println("Eco Friendly: " + ecoFriendly);
        System.out.println("Rating: " + rating);
        System.out.println("Quantity Sold: " + quantitySold);
        System.out.println("Packaging Type: " + packagingType);

    }
}