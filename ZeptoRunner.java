class ZeptoRunner {
    public static void main(String[] args) {
        String name = "Cup Noodles Chicken";
        double price = Zepto.getPrice(name);
        System.out.println("The price of " + name + " is: " + price);
    }
}
