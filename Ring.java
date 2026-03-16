class Ring {
    String brand;
    String material;
    int size;
    String color;
    int price;
    boolean diamond;
    String shape;
    int weight;
    String type;
    String gender;
    String occasion;
    String country;
    int rating;
    int reviews;
    String warranty;
    String plating;
    boolean adjustable;
    boolean handmade;
    String stoneType;
    boolean certified;

    Ring() {
        System.out.println("Default Ring Constructor Invoked");
    }

    Ring(String brand, String material, int size, String color, int price,boolean diamond, String shape, int weight, String type, String gender,String occasion, String country, int rating, int reviews,String warranty, String plating, boolean adjustable,boolean handmade, String stoneType, boolean certified) {

        this.brand = brand;
        this.material = material;
        this.size = size;
        this.color = color;
        this.price = price;
        this.diamond = diamond;
        this.shape = shape;
        this.weight = weight;
        this.type = type;
        this.gender = gender;
        this.occasion = occasion;
        this.country = country;
        this.rating = rating;
        this.reviews = reviews;
        this.warranty = warranty;
        this.plating = plating;
        this.adjustable = adjustable;
        this.handmade = handmade;
        this.stoneType = stoneType;
        this.certified = certified;

        System.out.println("Brand:" + brand + " Material:" + material +" Size:" + size + " Color:" + color + " Price:" + price +" Diamond:" + diamond + " Shape:" + shape +" Weight:" + weight + " Type:" + type +" Gender:" + gender + " Occasion:" + occasion +" Country:" + country + " Rating:" + rating +" Reviews:" + reviews + " Warranty:" + warranty +" Plating:" + plating + " Adjustable:" + adjustable +" Handmade:" + handmade + " Stone:" + stoneType +" Certified:" + certified);

    }
}