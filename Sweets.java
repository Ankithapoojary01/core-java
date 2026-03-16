class Sweets {
    String sweetName;
    String mainIngredient;
    int weightGrams;
    int price;
    boolean isSugarFree;
    int piecesPerBox;
    int boxesAvailable;
    int rating;
    int reviews;
    String brand;
    String country;
    int stock;
    int sold;
    boolean isFestivalSpecial;
    boolean isDrySweet;
    int expiryDays;
    int manufactureYear;
    int discount;
    boolean isVegetarian;
    String color;

    Sweets() {
        System.out.println("Default Sweets Constructor Invoked");
    }

    Sweets(String sweetName, String mainIngredient, int weightGrams, int price,boolean isSugarFree, int piecesPerBox, int boxesAvailable,int rating, int reviews, String brand, String country,int stock, int sold, boolean isFestivalSpecial, boolean isDrySweet,int expiryDays, int manufactureYear, int discount,boolean isVegetarian, String color) {

        this.sweetName = sweetName;
        this.mainIngredient = mainIngredient;
        this.weightGrams = weightGrams;
        this.price = price;
        this.isSugarFree = isSugarFree;
        this.piecesPerBox = piecesPerBox;
        this.boxesAvailable = boxesAvailable;
        this.rating = rating;
        this.reviews = reviews;
        this.brand = brand;
        this.country = country;
        this.stock = stock;
        this.sold = sold;
        this.isFestivalSpecial = isFestivalSpecial;
        this.isDrySweet = isDrySweet;
        this.expiryDays = expiryDays;
        this.manufactureYear = manufactureYear;
        this.discount = discount;
        this.isVegetarian = isVegetarian;
        this.color = color;

        System.out.println("Sweet:" + sweetName + " Ingredient:" + mainIngredient +" Weight:" + weightGrams + "g Price:" + price +" SugarFree:" + isSugarFree +" Pieces:" + piecesPerBox + " Boxes:" + boxesAvailable +" Rating:" + rating + " Reviews:" + reviews +" Brand:" + brand + " Country:" + country +" Stock:" + stock + " Sold:" + sold +" Festival:" + isFestivalSpecial + " DrySweet:" + isDrySweet +" ExpiryDays:" + expiryDays + " Mfg:" + manufactureYear +" Discount:" + discount + " Veg:" + isVegetarian +" Color:" + color);
    }
}
