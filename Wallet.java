class Wallet {
    String brand;
    String material;
    String color;
    int price;
    int compartments;
    boolean hasCoinPocket;
    int cardSlots;
    boolean RFIDProtected;
    int weight;
    String type;
    String country;
    int stock;
    int sold;
    int rating;
    int reviews;
    int discount;
    boolean waterproof;
    int warrantyMonths;
    String manufactureDate;
    String expiryDate;

    Wallet() {
        System.out.println("Default Wallet Constructor Invoked");
    }

    Wallet(String brand, String material, String color, int price, int compartments,boolean hasCoinPocket, int cardSlots, boolean RFIDProtected, int weight,String type, String country, int stock, int sold, int rating,int reviews, int discount, boolean waterproof, int warrantyMonths,String manufactureDate, String expiryDate) {

        this.brand = brand;
        this.material = material;
        this.color = color;
        this.price = price;
        this.compartments = compartments;
        this.hasCoinPocket = hasCoinPocket;
        this.cardSlots = cardSlots;
        this.RFIDProtected = RFIDProtected;
        this.weight = weight;
        this.type = type;
        this.country = country;
        this.stock = stock;
        this.sold = sold;
        this.rating = rating;
        this.reviews = reviews;
        this.discount = discount;
        this.waterproof = waterproof;
        this.warrantyMonths = warrantyMonths;
        this.manufactureDate = manufactureDate;
        this.expiryDate = expiryDate;

        System.out.println("Brand:" + brand + " Material:" + material + " Color:" + color +" Price:" + price + " Compartments:" + compartments +" CoinPocket:" + hasCoinPocket + " CardSlots:" + cardSlots +" RFID:" + RFIDProtected + " Weight:" + weight +" Type:" + type + " Country:" + country +" Stock:" + stock + " Sold:" + sold +" Rating:" + rating + " Reviews:" + reviews +" Discount:" + discount + " Waterproof:" + waterproof +" Warranty:" + warrantyMonths +" Mfg:" + manufactureDate + " Exp:" + expiryDate);
    }
}
