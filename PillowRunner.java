class PillowRunner {
	public static void main(String[] current) {
		Pillow pillow = new Pillow();
		pillow.pillowId = 601;
		pillow.brandName = "SleepWell";
		pillow.material = "Memory Foam";
		pillow.color = "White";
		pillow.size = "Queen";
		pillow.price = 899.99;
		pillow.weightInKg = 0.8;
		pillow.isWashable = true;
		pillow.isAvailable = true;
		pillow.shape = "Rectangle";
		System.out.println("Pillow ID: " + pillow.pillowId);
		System.out.println("Brand Name: " + pillow.brandName);
		System.out.println("Material: " + pillow.material);
		System.out.println("Color: " + pillow.color);
		System.out.println("Size: " + pillow.size);
		System.out.println("Price: " + pillow.price);
		System.out.println("Weight (kg): " + pillow.weightInKg);
		System.out.println("Is Washable: " + pillow.isWashable);
		System.out.println("Is Available: " + pillow.isAvailable);
		System.out.println("Shape: " + pillow.shape);
	}
}