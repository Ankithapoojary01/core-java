class Pastries {
    String name;
    String flavor;
    int price;
    int quantity;
    boolean eggless;
    int stock;
    int sold;
    int rating;
    int reviews;
    String bakery;
    String country;
    boolean fresh;
    int shelfLife;
    int piecesAvailable;
    int piecesSold;
    String creamType;
    int expiryYear;
    int manufactureYear;
    int discount;
    boolean sugarFree;

    Pastries() {
        System.out.println("Default Pastries Constructor Invoked");
    }

    Pastries(String name, String flavor, int price, int quantity,boolean eggless, int stock, int sold, int rating, int reviews,String bakery, String country, boolean fresh,int shelfLife, int piecesAvailable, int piecesSold,String creamType, int expiryYear, int manufactureYear,int discount, boolean sugarFree) {

        this.name = name;
        this.flavor = flavor;
        this.price = price;
        this.quantity = quantity;
        this.eggless = eggless;
        this.stock = stock;
        this.sold = sold;
        this.rating = rating;
        this.reviews = reviews;
        this.bakery = bakery;
        this.country = country;
        this.fresh = fresh;
        this.shelfLife = shelfLife;
        this.piecesAvailable = piecesAvailable;
        this.piecesSold = piecesSold;
        this.creamType = creamType;
        this.expiryYear = expiryYear;
        this.manufactureYear = manufactureYear;
        this.discount = discount;
        this.sugarFree = sugarFree;

        System.out.println("Name:" + name + " Flavor:" + flavor +" Price:" + price + " Quantity:" + quantity +" Eggless:" + eggless + " Stock:" + stock +" Sold:" + sold + " Rating:" + rating +" Reviews:" + reviews + " Bakery:" + bakery +" Country:" + country + " Fresh:" + fresh +" ShelfLife:" + shelfLife +" Available:" + piecesAvailable +" SoldPieces:" + piecesSold +" Cream:" + creamType +" Expiry:" + expiryYear +" Mfg:" + manufactureYear +" Discount:" + discount +" SugarFree:" + sugarFree);
    }
}
