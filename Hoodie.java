class Hoodie {
    String brand;
    String material;
    int price;
    int quantity;
    boolean oversized;
    int stock;
    int sold;
    int rating;
    int reviews;
    String manufacturer;
    String country;
    boolean winterWear;
    int warrantyYears;
    int piecesAvailable;
    int piecesSold;
    String color;
    int expiryYear;
    int manufactureYear;
    int discount;
    boolean zipper;

    Hoodie() {
        System.out.println("Default Hoodie Constructor Invoked");
    }

    Hoodie(String brand, String material, int price, int quantity,boolean oversized, int stock, int sold, int rating, int reviews,String manufacturer, String country, boolean winterWear,int warrantyYears, int piecesAvailable, int piecesSold,String color, int expiryYear, int manufactureYear,int discount, boolean zipper) {

        this.brand = brand;
        this.material = material;
        this.price = price;
        this.quantity = quantity;
        this.oversized = oversized;
        this.stock = stock;
        this.sold = sold;
        this.rating = rating;
        this.reviews = reviews;
        this.manufacturer = manufacturer;
        this.country = country;
        this.winterWear = winterWear;
        this.warrantyYears = warrantyYears;
        this.piecesAvailable = piecesAvailable;
        this.piecesSold = piecesSold;
        this.color = color;
        this.expiryYear = expiryYear;
        this.manufactureYear = manufactureYear;
        this.discount = discount;
        this.zipper = zipper;

        System.out.println("Brand:" + brand + " Material:" + material +" Price:" + price + " Quantity:" + quantity +" Oversized:" + oversized + " Stock:" + stock +" Sold:" + sold + " Rating:" + rating +" Reviews:" + reviews + " Manufacturer:" + manufacturer +" Country:" + country + " WinterWear:" + winterWear +" Warranty:" + warrantyYears +" Available:" + piecesAvailable +" SoldPieces:" + piecesSold +" Color:" + color +" Expiry:" + expiryYear +" Mfg:" + manufactureYear +" Discount:" + discount +" Zipper:" + zipper);
    }
}
