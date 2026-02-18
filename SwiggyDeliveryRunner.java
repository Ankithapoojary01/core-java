class SwiggyDeliveryRunner {
    public static void main(String[] args) {
        String name = "Veg Wrap";
        double price = SwiggyDelivery.getPrice(name);
        System.out.println("The price of " + name + " is: " + price);
    }
}
