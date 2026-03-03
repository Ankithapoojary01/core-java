class SanitizerRunner {
	public static void main(String[] current) {
		Sanitizer sanitizer = new Sanitizer();
		sanitizer.productId = 901;
		sanitizer.brandName = "Dettol";
		sanitizer.volumeInMl = 100.0;
		sanitizer.price = 55.75;
		sanitizer.fragrance = "Lemon Fresh";
		sanitizer.alcoholPercentage = 70.0;
		sanitizer.isHerbal = false;
		sanitizer.isAvailable = true;
		sanitizer.manufacturingDate = "20-01-2026";
		sanitizer.expiryDate = "20-01-2028";
		System.out.println("Product ID: " + sanitizer.productId);
		System.out.println("Brand Name: " + sanitizer.brandName);
		System.out.println("Volume (ml): " + sanitizer.volumeInMl);
		System.out.println("Price: " + sanitizer.price);
		System.out.println("Fragrance: " + sanitizer.fragrance);
		System.out.println("Alcohol Percentage: " + sanitizer.alcoholPercentage);
		System.out.println("Is Herbal: " + sanitizer.isHerbal);
		System.out.println("Is Available: " + sanitizer.isAvailable);
		System.out.println("Manufacturing Date: " + sanitizer.manufacturingDate);
		System.out.println("Expiry Date: " + sanitizer.expiryDate);
	}
}