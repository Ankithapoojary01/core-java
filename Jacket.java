class Jacket {
    String brand;
    String material;
    int price;
    int quantity;
    boolean waterproof;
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
    boolean hooded;

    Jacket() {
        System.out.println("Default Jacket Constructor Invoked");
    }

    Jacket(String brand, String material, int price, int quantity,boolean waterproof, int stock, int sold, int rating, int reviews,String manufacturer, String country, boolean winterWear,int warrantyYears, int piecesAvailable, int piecesSold,String color, int expiryYear, int manufactureYear,int discount, boolean hooded) {

        this.brand = brand;
        this.material = material;
        this.price = price;
        this.quantity = quantity;
        this.waterproof = waterproof;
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
        this.hooded = hooded;

        System.out.println("Brand:" + brand + " Material:" + material +" Price:" + price + " Quantity:" + quantity +" Waterproof:" + waterproof + " Stock:" + stock +" Sold:" + sold + " Rating:" + rating +" Reviews:" + reviews + " Manufacturer:" + manufacturer +" Country:" + country + " WinterWear:" + winterWear +" Warranty:" + warrantyYears +" Available:" + piecesAvailable +" SoldPieces:" + piecesSold +" Color:" + color +" Expiry:" + expiryYear +" Mfg:" + manufactureYear +" Discount:" + discount +" Hooded:" + hooded);
    }
}
