class ZomatoDeliveryRunner {
    public static void main(String[] args) {
        String name = "Margherita Pizza";
        double price = ZomatoDelivery.getPrice(name);
        System.out.println("The price of " + name + " is: " + price);
    }
}
