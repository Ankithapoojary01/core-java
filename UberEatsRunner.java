class UberEatsRunner {
    public static void main(String[] args) {
        String name = "Chicken Shawarma";
        double price = UberEats.getPrice(name);
        System.out.println("The price of " + name + " is: " + price);
    }
}
