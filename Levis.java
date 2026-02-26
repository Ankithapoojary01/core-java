class Levis {
    static String brandName;
    static String clothType;
    static String size;
    static String color;
    static String gender;
    static String material;
    static String price;
    static String discount;
    static String isReturnAvailable;
    static String isExchangeAvailable;
    static String rating;
    static String stockAvailable;
    public static boolean createCloth(String bName, String cType,String s, String col,String gen, String mat,String p, String dis,String returnOpt, String exchangeOpt,String rate, String stock) {
        boolean isClothCreated = false;
        boolean isBrandValid = false;
        boolean isTypeValid = false;
        boolean isSizeValid = false;
        boolean isColorValid = false;
        boolean isGenderValid = false;
        boolean isMaterialValid = false;
        boolean isPriceValid = false;
        boolean isDiscountValid = false;
        boolean isReturnValid = false;
        boolean isExchangeValid = false;
        boolean isRatingValid = false;
        boolean isStockValid = false;
        if (bName != null && !bName.isEmpty()) {
            System.out.println("Brand Name is valid");
            brandName = bName;
            isBrandValid = true;
        } else {
            System.out.println("Brand Name is not valid");
        }

        if (cType != null && !cType.isEmpty()) {
            System.out.println("Cloth Type is valid");
            clothType = cType;
            isTypeValid = true;
        } else {
            System.out.println("Cloth Type is not valid");
        }

        if (s != null && !s.isEmpty()) {
            System.out.println("Size is valid");
            size = s;
            isSizeValid = true;
        } else {
            System.out.println("Size is not valid");
        }

        if (col != null && !col.isEmpty()) {
            System.out.println("Color is valid");
            color = col;
            isColorValid = true;
        } else {
            System.out.println("Color is not valid");
        }

        if (gen != null && !gen.isEmpty()) {
            System.out.println("Gender is valid");
            gender = gen;
            isGenderValid = true;
        } else {
            System.out.println("Gender is not valid");
        }

        if (mat != null && !mat.isEmpty()) {
            System.out.println("Material is valid");
            material = mat;
            isMaterialValid = true;
        } else {
            System.out.println("Material is not valid");
        }

        if (p != null && !p.isEmpty()) {
            System.out.println("Price is valid");
            price = p;
            isPriceValid = true;
        } else {
            System.out.println("Price is not valid");
        }

        if (dis != null && !dis.isEmpty()) {
            System.out.println("Discount is valid");
            discount = dis;
            isDiscountValid = true;
        } else {
            System.out.println("Discount is not valid");
        }

        if (returnOpt != null && !returnOpt.isEmpty()) {
            System.out.println("Return Option is valid");
            isReturnAvailable = returnOpt;
            isReturnValid = true;
        } else {
            System.out.println("Return Option is not valid");
        }

        if (exchangeOpt != null && !exchangeOpt.isEmpty()) {
            System.out.println("Exchange Option is valid");
            isExchangeAvailable = exchangeOpt;
            isExchangeValid = true;
        } else {
            System.out.println("Exchange Option is not valid");
        }

        if (rate != null && !rate.isEmpty()) {
            System.out.println("Rating is valid");
            rating = rate;
            isRatingValid = true;
        } else {
            System.out.println("Rating is not valid");
        }

        if (stock != null && !stock.isEmpty()) {
            System.out.println("Stock Availability is valid");
            stockAvailable = stock;
            isStockValid = true;
        } else {
            System.out.println("Stock Availability is not valid");
        }
		
        if (isBrandValid && isTypeValid && isSizeValid && isColorValid && isGenderValid && isMaterialValid && isPriceValid && isDiscountValid && isReturnValid && isExchangeValid && isRatingValid && isStockValid) {
            isClothCreated = true;
        }
        return isClothCreated;
    }
    public static void getCloth() {
        System.out.println("Cloth created successfully");
        System.out.println("Brand Name : " + brandName);
        System.out.println("Cloth Type : " + clothType);
        System.out.println("Size : " + size);
        System.out.println("Color : " + color);
        System.out.println("Gender : " + gender);
        System.out.println("Material : " + material);
        System.out.println("Price : " + price);
        System.out.println("Discount : " + discount);
        System.out.println("Return Available : " + isReturnAvailable);
        System.out.println("Exchange Available : " + isExchangeAvailable);
        System.out.println("Rating : " + rating);
        System.out.println("Stock Available : " + stockAvailable);
    }
}