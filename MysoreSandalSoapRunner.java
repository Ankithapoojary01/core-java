class MysoreSandalSoapRunner {
	public static void main(String[] current) {
		MysoreSandalSoap soap = new MysoreSandalSoap();
		soap.soapId = 401;
		soap.brandName = "Mysore Sandal Soap";
		soap.manufacturer = "Karnataka Soaps and Detergents Limited";
		soap.weightInGrams = 125.0;
		soap.price = 45.50;
		soap.fragrance = "Sandalwood";
		soap.isHerbal = true;
		soap.isAvailable = true;
		soap.manufacturingDate = "10-01-2026";
		soap.expiryDate = "10-01-2029";
		System.out.println("Soap ID: " +soap.soapId);
		System.out.println("Brand Name: " +soap.brandName);
		System.out.println("Manufacturer: " +soap.manufacturer);
		System.out.println("Weight (grams): " +soap.weightInGrams);
		System.out.println("Price: " +soap.price);
		System.out.println("Fragrance: " +soap.fragrance);
		System.out.println("Is Herbal: " +soap.isHerbal);
		System.out.println("Is Available: " +soap.isAvailable);
		System.out.println("Manufacturing Date: " +soap.manufacturingDate);
		System.out.println("Expiry Date: " +soap.expiryDate);
	}
}