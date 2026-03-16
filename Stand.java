class Stand {
    String type;
    String material;
    double height;
    double width;
    int capacity;
    String color;
    boolean foldable;
    double price;
    String shape;
    int durabilityYears;
    String brand;
    boolean adjustable;
    double weight;
    String usage;
    int levels;
    String origin;
    boolean portable;
    int stock;
    String finish;
    double rating;

    Stand(String type, String material, double height, double width, int capacity,String color, boolean foldable, double price, String shape,int durabilityYears, String brand, boolean adjustable, double weight,String usage, int levels, String origin, boolean portable,int stock, String finish, double rating) {

        this.type = type;
        this.material = material;
        this.height = height;
        this.width = width;
        this.capacity = capacity;
        this.color = color;
        this.foldable = foldable;
        this.price = price;
        this.shape = shape;
        this.durabilityYears = durabilityYears;
        this.brand = brand;
        this.adjustable = adjustable;
        this.weight = weight;
        this.usage = usage;
        this.levels = levels;
        this.origin = origin;
        this.portable = portable;
        this.stock = stock;
        this.finish = finish;
        this.rating = rating;
    }

    void display() {
        System.out.println("Type: " + type);
        System.out.println("Material: " + material);
        System.out.println("Height: " + height);
        System.out.println("Width: " + width);
        System.out.println("Capacity: " + capacity);
        System.out.println("Color: " + color);
        System.out.println("Foldable: " + foldable);
        System.out.println("Price: " + price);
        System.out.println("Shape: " + shape);
        System.out.println("Durability (Years): " + durabilityYears);
        System.out.println("Brand: " + brand);
        System.out.println("Adjustable: " + adjustable);
        System.out.println("Weight: " + weight);
        System.out.println("Usage: " + usage);
        System.out.println("Levels: " + levels);
        System.out.println("Origin: " + origin);
        System.out.println("Portable: " + portable);
        System.out.println("Stock: " + stock);
        System.out.println("Finish: " + finish);
        System.out.println("Rating: " + rating);

    }
}