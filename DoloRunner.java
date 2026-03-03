class DoloRunner {
	public static void main(String[] current) {
		Dolo tablet = new Dolo();
		tablet.medicineId = 501;
		tablet.medicineName = "Dolo 650";
		tablet.manufacturer = "Micro Labs Ltd";
		tablet.dosageInMg = 650;
		tablet.price = 30.75;
		tablet.quantityPerStrip = 15;
		tablet.isPrescriptionRequired = false;
		tablet.isAvailable = true;
		tablet.manufacturingDate = "15-01-2026";
		tablet.expiryDate = "15-01-2029";
		System.out.println("Medicine ID: " + tablet.medicineId);
		System.out.println("Medicine Name: " + tablet.medicineName);
		System.out.println("Manufacturer: " + tablet.manufacturer);
		System.out.println("Dosage (mg): " + tablet.dosageInMg);
		System.out.println("Price: " + tablet.price);
		System.out.println("Quantity per strip: " + tablet.quantityPerStrip);
		System.out.println("Is prescription required: " + tablet.isPrescriptionRequired);
		System.out.println("Is available: " + tablet.isAvailable);
		System.out.println("Manufacturing Date: " + tablet.manufacturingDate);
		System.out.println("Expiry Date: " + tablet.expiryDate);
	}
}