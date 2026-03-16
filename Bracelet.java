class Bracelet {
    String brand;
    String material;
    int size;
    int price;
    boolean isGold;
    int piecesPerSet;
    int setsAvailable;
    int rating;
    int reviews;
    String manufacturer;
    String country;
    int stock;
    int sold;
    boolean isHandmade;
    boolean isAdjustable;
    int warrantyMonths;
    int manufactureYear;
    int discount;
    boolean isWaterproof;
    String color;

    Bracelet() {
        System.out.println("Default Bracelet Constructor Invoked");
    }

    Bracelet(String brand, String material, int size, int price,
              boolean isGold, int piecesPerSet, int setsAvailable,
              int rating, int reviews, String manufacturer, String country,
              int stock, int sold, boolean isHandmade, boolean isAdjustable,
              int warrantyMonths, int manufactureYear, int discount,
              boolean isWaterproof, String color) {

        this.brand = brand;
        this.material = material;
        this.size = size;
        this.price = price;
        this.isGold = isGold;
        this.piecesPerSet = piecesPerSet;
        this.setsAvailable = setsAvailable;
        this.rating = rating;
        this.reviews = reviews;
        this.manufacturer = manufacturer;
        this.country = country;
        this.stock = stock;
        this.sold = sold;
        this.isHandmade = isHandmade;
        this.isAdjustable = isAdjustable;
        this.warrantyMonths = warrantyMonths;
        this.manufactureYear = manufactureYear;
        this.discount = discount;
        this.isWaterproof = isWaterproof;
        this.color = color;

        System.out.println("Brand:" + brand + " Material:" + material +" Size:" + size + " Price:" + price +" Gold:" + isGold +" Pieces:" + piecesPerSet + " Sets:" + setsAvailable +" Rating:" + rating + " Reviews:" + reviews +" Manufacturer:" + manufacturer + " Country:" + country +" Stock:" + stock + " Sold:" + sold +" Handmade:" + isHandmade + " Adjustable:" + isAdjustable +" Warranty:" + warrantyMonths + " months Mfg:" + manufactureYear +" Discount:" + discount + " Waterproof:" + isWaterproof +" Color:" + color);
    }
}
