class AgarbhattiRunner {
	public static void main(String[] current) {
		Agarbhatti agarbatti = new Agarbhatti();
		agarbatti.productId = 801;
		agarbatti.brandName = "Cycle Pure";
		agarbatti.fragrance = "Sandalwood";
		agarbatti.sticksPerBox = 40;
		agarbatti.price = 60.00;
		agarbatti.lengthInCm = 20.5;
		agarbatti.isHerbal = true;
		agarbatti.isAvailable = true;
		agarbatti.manufacturingDate = "05-02-2026";
		agarbatti.expiryDate = "05-02-2029";
		System.out.println("Product ID: " + agarbatti.productId);
		System.out.println("Brand Name: " + agarbatti.brandName);
		System.out.println("Fragrance: " + agarbatti.fragrance);
		System.out.println("Sticks per Box: " + agarbatti.sticksPerBox);
		System.out.println("Price: " + agarbatti.price);
		System.out.println("Length (cm): " + agarbatti.lengthInCm);
		System.out.println("Is Herbal: " + agarbatti.isHerbal);
		System.out.println("Is Available: " + agarbatti.isAvailable);
		System.out.println("Manufacturing Date: " + agarbatti.manufacturingDate);
		System.out.println("Expiry Date: " + agarbatti.expiryDate);
	}
}