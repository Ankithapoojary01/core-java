class Shoe {
    String brand;
    String type;
    String color;
    int size;
    int price;
    boolean sportsUse;
    String material;
    int weight;
    String gender;
    int stock;
    int sold;
    int rating;
    int reviews;
    int discount;
    boolean waterproof;
    String soleType;
    int warrantyMonths;
    String country;
    String manufactureDate;
    String expiryDate;

    Shoe() {
        System.out.println("Default Shoe Constructor Invoked");
    }

    Shoe(String brand, String type, String color, int size, int price,boolean sportsUse, String material, int weight, String gender,int stock, int sold, int rating, int reviews, int discount,boolean waterproof, String soleType, int warrantyMonths,String country, String manufactureDate, String expiryDate) {

        this.brand = brand;
        this.type = type;
        this.color = color;
        this.size = size;
        this.price = price;
        this.sportsUse = sportsUse;
        this.material = material;
        this.weight = weight;
        this.gender = gender;
        this.stock = stock;
        this.sold = sold;
        this.rating = rating;
        this.reviews = reviews;
        this.discount = discount;
        this.waterproof = waterproof;
        this.soleType = soleType;
        this.warrantyMonths = warrantyMonths;
        this.country = country;
        this.manufactureDate = manufactureDate;
        this.expiryDate = expiryDate;

        System.out.println("Brand:" + brand + " Type:" + type + " Color:" + color +" Size:" + size + " Price:" + price + " Sports:" + sportsUse +" Material:" + material + " Weight:" + weight +" Gender:" + gender + " Stock:" + stock +" Sold:" + sold + " Rating:" + rating +" Reviews:" + reviews + " Discount:" + discount +" Waterproof:" + waterproof + " Sole:" + soleType +" Warranty:" + warrantyMonths + " Country:" + country +" Mfg:" + manufactureDate + " Exp:" + expiryDate);
    }
}
