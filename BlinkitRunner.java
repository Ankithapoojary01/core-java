class BlinkitRunner {
    public static void main(String[] args) {
        String name = "Veg Sandwich Spread";
        double price = Blinkit.getPrice(name);
        System.out.println("The price of " + name + " is: " + price);
    }
}
