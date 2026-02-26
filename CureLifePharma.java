class CureLifePharma {
    static String companyName;
    static String medicineName;
    static String dosage;
    static String medicineType;    
    static String price;
    static String expiryDate;
    static String manufacturerCountry;
    static String prescriptionRequired;
    public static boolean createMedicine(String cName, String mName,String d, String mType,String p, String expiry,String country, String prescription) {
        boolean isMedicineCreated = false;
        boolean isCompanyValid = false;
        boolean isMedicineValid = false;
        boolean isDosageValid = false;
        boolean isTypeValid = false;
        boolean isPriceValid = false;
        boolean isExpiryValid = false;
        boolean isCountryValid = false;
        boolean isPrescriptionValid = false;

        if (cName != null && !cName.isEmpty()) {
            System.out.println("Company Name is valid");
            companyName = cName;
            isCompanyValid = true;
        } else {
            System.out.println("Company Name is not valid");
        }

        if (mName != null && !mName.isEmpty()) {
            System.out.println("Medicine Name is valid");
            medicineName = mName;
            isMedicineValid = true;
        } else {
            System.out.println("Medicine Name is not valid");
        }

        if (d != null && !d.isEmpty()) {
            System.out.println("Dosage is valid");
            dosage = d;
            isDosageValid = true;
        } else {
            System.out.println("Dosage is not valid");
        }

        if (mType != null && !mType.isEmpty()) {
            System.out.println("Medicine Type is valid");
            medicineType = mType;
            isTypeValid = true;
        } else {
            System.out.println("Medicine Type is not valid");
        }

        if (p != null && !p.isEmpty()) {
            System.out.println("Price is valid");
            price = p;
            isPriceValid = true;
        } else {
            System.out.println("Price is not valid");
        }

        if (expiry != null && !expiry.isEmpty()) {
            System.out.println("Expiry Date is valid");
            expiryDate = expiry;
            isExpiryValid = true;
        } else {
            System.out.println("Expiry Date is not valid");
        }

        if (country != null && !country.isEmpty()) {
            System.out.println("Manufacturer Country is valid");
            manufacturerCountry = country;
            isCountryValid = true;
        } else {
            System.out.println("Manufacturer Country is not valid");
        }

        if (prescription != null && !prescription.isEmpty()) {
            System.out.println("Prescription Requirement is valid");
            prescriptionRequired = prescription;
            isPrescriptionValid = true;
        } else {
            System.out.println("Prescription Requirement is not valid");
        }

        if (isCompanyValid && isMedicineValid && isDosageValid && isTypeValid && isPriceValid && isExpiryValid && isCountryValid && isPrescriptionValid) {
            isMedicineCreated = true;
        }
        return isMedicineCreated;
    }
    public static void getMedicine() {
        System.out.println("Medicine created successfully");
        System.out.println("Company Name : " + companyName);
        System.out.println("Medicine Name : " + medicineName);
        System.out.println("Dosage : " + dosage);
        System.out.println("Medicine Type : " + medicineType);
        System.out.println("Price : " + price);
        System.out.println("Expiry Date : " + expiryDate);
        System.out.println("Manufacturer Country : " + manufacturerCountry);
        System.out.println("Prescription Required : " + prescriptionRequired);
    }
}