class JulabJamun {
    String brand;
    String type;
    int price;
    int quantity;
    boolean sugarFree;
    int stock;
    int sold;
    int rating;
    int reviews;
    String manufacturer;
    String country;
    boolean fresh;
    int shelfLife;
    int piecesAvailable;
    int piecesSold;
    String color;
    int expiryYear;
    int manufactureYear;
    int discount;
    boolean soft;

    JulabJamun() {
        System.out.println("Default JulabJamun Constructor Invoked");
    }

    JulabJamun(String brand, String type, int price, int quantity,boolean sugarFree, int stock, int sold, int rating, int reviews,String manufacturer, String country, boolean fresh,int shelfLife, int piecesAvailable, int piecesSold,String color, int expiryYear, int manufactureYear,int discount, boolean soft) {

        this.brand = brand;
        this.type = type;
        this.price = price;
        this.quantity = quantity;
        this.sugarFree = sugarFree;
        this.stock = stock;
        this.sold = sold;
        this.rating = rating;
        this.reviews = reviews;
        this.manufacturer = manufacturer;
        this.country = country;
        this.fresh = fresh;
        this.shelfLife = shelfLife;
        this.piecesAvailable = piecesAvailable;
        this.piecesSold = piecesSold;
        this.color = color;
        this.expiryYear = expiryYear;
        this.manufactureYear = manufactureYear;
        this.discount = discount;
        this.soft = soft;

        System.out.println("Brand:" + brand + " Type:" + type +" Price:" + price + " Quantity:" + quantity +" SugarFree:" + sugarFree + " Stock:" + stock +" Sold:" + sold + " Rating:" + rating +" Reviews:" + reviews + " Manufacturer:" + manufacturer +" Country:" + country + " Fresh:" + fresh +" ShelfLife:" + shelfLife +" Available:" + piecesAvailable +" SoldPieces:" + piecesSold +" Color:" + color +" Expiry:" + expiryYear +" Mfg:" + manufactureYear +" Discount:" + discount +" Soft:" + soft);
    }
}
