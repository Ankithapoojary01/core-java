class Colddrinks {
    String brand;
    String type;
    int price;
    int volume;
    boolean isCarbonated;
    int stock;
    int sold;
    int rating;
    int reviews;
    String manufacturer;
    String country;
    boolean sugarFree;
    int expiryYear;
    int piecesAvailable;
    int piecesSold;
    String flavor;
    int manufactureYear;
    int discount;
    boolean isChilled;
    boolean isReusableBottle;

    Colddrinks() {
        System.out.println("Default Colddrinks Constructor Invoked");
    }

    Colddrinks(String brand, String type, int price, int volume,boolean isCarbonated, int stock, int sold, int rating, int reviews,String manufacturer, String country, boolean sugarFree,int expiryYear, int piecesAvailable, int piecesSold,String flavor, int manufactureYear,int discount, boolean isChilled, boolean isReusableBottle) {

        this.brand = brand;
        this.type = type;
        this.price = price;
        this.volume = volume;
        this.isCarbonated = isCarbonated;
        this.stock = stock;
        this.sold = sold;
        this.rating = rating;
        this.reviews = reviews;
        this.manufacturer = manufacturer;
        this.country = country;
        this.sugarFree = sugarFree;
        this.expiryYear = expiryYear;
        this.piecesAvailable = piecesAvailable;
        this.piecesSold = piecesSold;
        this.flavor = flavor;
        this.manufactureYear = manufactureYear;
        this.discount = discount;
        this.isChilled = isChilled;
        this.isReusableBottle = isReusableBottle;

        System.out.println("Brand:" + brand + " Type:" + type +" Price:" + price + " Volume:" + volume +" Carbonated:" + isCarbonated + " Stock:" + stock +" Sold:" + sold + " Rating:" + rating +" Reviews:" + reviews + " Manufacturer:" + manufacturer +" Country:" + country + " SugarFree:" + sugarFree +" Expiry:" + expiryYear +" Available:" + piecesAvailable +" SoldPieces:" + piecesSold +" Flavor:" + flavor +" Mfg:" + manufactureYear +" Discount:" + discount +" Chilled:" + isChilled +" ReusableBottle:" + isReusableBottle);
    }
}
