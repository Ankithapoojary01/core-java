class Sunscreen {
    String brand;
    int spf;
    String type;
    String skinType;
    boolean waterResistant;
    int price;
    String expiry;
    String manufacture;
    int quantity;
    String country;
    boolean fragranceFree;
    String usage;
    int rating;
    int reviews;
    String dermatologist;
    String packaging;
    int paRating;
    boolean matteFinish;
    boolean mineral;
    boolean tinted;

    Sunscreen() {
        System.out.println("Default Sunscreen Constructor Invoked");
    }

    Sunscreen(String brand, int spf, String type, String skinType, boolean waterResistant,int price, String expiry, String manufacture, int quantity, String country,boolean fragranceFree, String usage, int rating, int reviews,String dermatologist, String packaging, int paRating,boolean matteFinish, boolean mineral, boolean tinted) {

        this.brand = brand;
        this.spf = spf;
        this.type = type;
        this.skinType = skinType;
        this.waterResistant = waterResistant;
        this.price = price;
        this.expiry = expiry;
        this.manufacture = manufacture;
        this.quantity = quantity;
        this.country = country;
        this.fragranceFree = fragranceFree;
        this.usage = usage;
        this.rating = rating;
        this.reviews = reviews;
        this.dermatologist = dermatologist;
        this.packaging = packaging;
        this.paRating = paRating;
        this.matteFinish = matteFinish;
        this.mineral = mineral;
        this.tinted = tinted;

        System.out.println("Brand:" + brand + " SPF:" + spf + " Type:" + type +" SkinType:" + skinType + " WaterResistant:" + waterResistant +" Price:" + price + " Expiry:" + expiry + " Mfg:" + manufacture +" Quantity:" + quantity + " Country:" + country +" FragranceFree:" + fragranceFree + " Usage:" + usage +" Rating:" + rating + " Reviews:" + reviews +" Dermatologist:" + dermatologist + " Packaging:" + packaging +" PA:" + paRating + " Matte:" + matteFinish +" Mineral:" + mineral + " Tinted:" + tinted);

    }
}