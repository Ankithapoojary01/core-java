class Specs {
    String brand;
    String frameType;
    int price;
    int size;
    boolean powerLens;
    int stock;
    int sold;
    int rating;
    int reviews;
    String manufacturer;
    String country;
    boolean uvProtection;
    int warrantyYears;
    int piecesAvailable;
    int piecesSold;
    String color;
    int expiryYear;
    int manufactureYear;
    int discount;
    boolean antiGlare;

    Specs() {
        System.out.println("Default Specs Constructor Invoked");
    }

    Specs(String brand, String frameType, int price, int size,boolean powerLens, int stock, int sold, int rating, int reviews,String manufacturer, String country, boolean uvProtection,int warrantyYears, int piecesAvailable, int piecesSold,String color, int expiryYear, int manufactureYear,int discount, boolean antiGlare) {

        this.brand = brand;
        this.frameType = frameType;
        this.price = price;
        this.size = size;
        this.powerLens = powerLens;
        this.stock = stock;
        this.sold = sold;
        this.rating = rating;
        this.reviews = reviews;
        this.manufacturer = manufacturer;
        this.country = country;
        this.uvProtection = uvProtection;
        this.warrantyYears = warrantyYears;
        this.piecesAvailable = piecesAvailable;
        this.piecesSold = piecesSold;
        this.color = color;
        this.expiryYear = expiryYear;
        this.manufactureYear = manufactureYear;
        this.discount = discount;
        this.antiGlare = antiGlare;

        System.out.println("Brand:" + brand + " Frame:" + frameType +" Price:" + price + " Size:" + size +" PowerLens:" + powerLens + " Stock:" + stock +" Sold:" + sold + " Rating:" + rating +" Reviews:" + reviews + " Manufacturer:" + manufacturer +" Country:" + country + " UVProtection:" + uvProtection +" Warranty:" + warrantyYears +" Available:" + piecesAvailable +" SoldPieces:" + piecesSold +" Color:" + color +" Expiry:" + expiryYear +" Mfg:" + manufactureYear +" Discount:" + discount +" AntiGlare:" + antiGlare);
    }
}
