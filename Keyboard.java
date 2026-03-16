class Keyboard {
    String brand;
    String type;
    String color;
    int keys;
    int price;
    boolean wireless;
    int rating;
    int reviews;
    String layout;
    boolean backlit;
    int weight;
    int stock;
    int sold;
    String connectionType;
    String country;
    int warranty;
    boolean mechanical;
    int batteryLife;
    String manufactureDate;
    String switchType;

    Keyboard() {
        System.out.println("Default Keyboard Constructor Invoked");
    }

    Keyboard(String brand, String type, String color, int keys, int price,
             boolean wireless, int rating, int reviews, String layout,
             boolean backlit, int weight, int stock, int sold,
             String connectionType, String country, int warranty,
             boolean mechanical, int batteryLife,
             String manufactureDate, String switchType) {

        this.brand = brand;
        this.type = type;
        this.color = color;
        this.keys = keys;
        this.price = price;
        this.wireless = wireless;
        this.rating = rating;
        this.reviews = reviews;
        this.layout = layout;
        this.backlit = backlit;
        this.weight = weight;
        this.stock = stock;
        this.sold = sold;
        this.connectionType = connectionType;
        this.country = country;
        this.warranty = warranty;
        this.mechanical = mechanical;
        this.batteryLife = batteryLife;
        this.manufactureDate = manufactureDate;
        this.switchType = switchType;

        System.out.println("Brand:" + brand + " Type:" + type + " Color:" + color +" Keys:" + keys + " Price:" + price + " Wireless:" + wireless +" Rating:" + rating + " Reviews:" + reviews +" Layout:" + layout + " Backlit:" + backlit +" Weight:" + weight + " Stock:" + stock +" Sold:" + sold + " Connection:" + connectionType +" Country:" + country + " Warranty:" + warranty +" Mechanical:" + mechanical + " Battery:" + batteryLife +" Mfg:" + manufactureDate + " Switch:" + switchType);
    }
}
