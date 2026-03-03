class MatRunner{
	public static void main(String[] current) {
		Mat mat = new Mat();
		mat.matId = 701;
		mat.brandName = "YogaPro";
		mat.material = "Rubber";
		mat.color = "Blue";
		mat.size = "6x2 feet";
		mat.price = 1299.50;
		mat.thicknessInMm = 8.0;
		mat.isWaterproof = true;
		mat.isFoldable = true;
		mat.shape = "Rectangle";
		System.out.println("Mat ID: " + mat.matId);
		System.out.println("Brand Name: " + mat.brandName);
		System.out.println("Material: " + mat.material);
		System.out.println("Color: " + mat.color);
		System.out.println("Size: " + mat.size);
		System.out.println("Price: " + mat.price);
		System.out.println("Thickness (mm): " + mat.thicknessInMm);
		System.out.println("Is Waterproof: " + mat.isWaterproof);
		System.out.println("Is Foldable: " + mat.isFoldable);
		System.out.println("Shape: " + mat.shape);
	}
}