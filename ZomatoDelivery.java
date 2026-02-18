class ZomatoDelivery {
    static double getPrice(String foodName) {
        double price = 0.0;

        if(foodName=="Margherita Pizza") {
            price = 220.0;
            return price;
        }
        else if(foodName=="Veg Burger"){
            price = 99.00;
            return price;
        }
        else if(foodName=="Masala Samosa") {
            price = 25.00;
            return price;
        }
        else if(foodName=="Chicken Biryani") {
            price = 129.00;
            return price;
        }
        else if(foodName=="Chicken Kabab") {
            price = 49.00;
            return price;
        }
        else if(foodName=="Paneer Chilli Dry") {
            price = 179.00;
            return price;
        }
        else if(foodName=="Vanilla Ice Cream") {
            price = 78.00;
            return price;
        }
        else if(foodName=="Plain Idli") {
            price = 45.00;
            return price;
        }
        else if(foodName=="Veg Pulav") {
            price = 55.00;
            return price;
        }
        else if(foodName=="Masala Dosa") {
            price = 30.00;
            return price;
        }
        else {
            System.out.println("Food not found");
        }

        return price;
    }
}
