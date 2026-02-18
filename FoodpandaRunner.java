class FoodpandaRunner {
    public static void main(String[] args) {
        String name = "Singapore Noodles";
        double price = Foodpanda.getPrice(name);
        System.out.println("The price of " + name + " is: " + price);
    }
}
