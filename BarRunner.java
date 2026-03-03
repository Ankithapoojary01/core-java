class BarRunner{
	public static void main(String[] current){
		Bar bar = new Bar();
		bar.barId = 201;
		bar.barName = "Night Vibes";
		bar.barLocation = "Mangalore";
		bar.totalTables = 25;
		bar.averageDrinkPrice = 350.50;
		bar.isOpen = true;
		bar.hasLiveMusic = true;
		bar.servesFood = true;
		bar.openingTime = "5:00 PM";
		bar.closingTime = "12:00 AM";
		System.out.println("The bar id is: " +bar.barId);
		System.out.println("The bar name is: " +bar.barName);
		System.out.println("The bar location is: " +bar.barLocation);
		System.out.println("Total tables: " +bar.totalTables);
		System.out.println("Average drink price: " +bar.averageDrinkPrice);
		System.out.println("Is bar open: " +bar.isOpen);
		System.out.println("Has live music: " +bar.hasLiveMusic);
		System.out.println("Serves food: " +bar.servesFood);
		System.out.println("Opening time: " +bar.openingTime);
		System.out.println("Closing time: " +bar.closingTime);
	}
}