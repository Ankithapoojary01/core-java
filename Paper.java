class Paper {
    String type;
    String color;
    double length;
    double width;
    int gsm;
    String brand;
    boolean recycled;
    double pricePerPack;
    String texture;
    int sheetsPerPack;
    String size;
    boolean waterproof;
    double thickness;
    String usage;
    int brightness;
    String origin;
    boolean ecoFriendly;
    int stock;
    String finish;
    double weight;

    Paper(String type, String color, double length, double width, int gsm,String brand, boolean recycled, double pricePerPack, String texture,int sheetsPerPack, String size, boolean waterproof, double thickness,String usage, int brightness, String origin, boolean ecoFriendly,int stock, String finish, double weight) {

        this.type = type;
        this.color = color;
        this.length = length;
        this.width = width;
        this.gsm = gsm;
        this.brand = brand;
        this.recycled = recycled;
        this.pricePerPack = pricePerPack;
        this.texture = texture;
        this.sheetsPerPack = sheetsPerPack;
        this.size = size;
        this.waterproof = waterproof;
        this.thickness = thickness;
        this.usage = usage;
        this.brightness = brightness;
        this.origin = origin;
        this.ecoFriendly = ecoFriendly;
        this.stock = stock;
        this.finish = finish;
        this.weight = weight;
    }

    void display() {
        System.out.println("Type: " + type);
        System.out.println("Color: " + color);
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("GSM: " + gsm);
        System.out.println("Brand: " + brand);
        System.out.println("Recycled: " + recycled);
        System.out.println("Price per Pack: " + pricePerPack);
        System.out.println("Texture: " + texture);
        System.out.println("Sheets per Pack: " + sheetsPerPack);
        System.out.println("Size: " + size);
        System.out.println("Waterproof: " + waterproof);
        System.out.println("Thickness: " + thickness);
        System.out.println("Usage: " + usage);
        System.out.println("Brightness: " + brightness);
        System.out.println("Origin: " + origin);
        System.out.println("Eco Friendly: " + ecoFriendly);
        System.out.println("Stock: " + stock);
        System.out.println("Finish: " + finish);
        System.out.println("Weight: " + weight);

    }
}