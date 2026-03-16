class MapData {
    String name;
    String type;
    String region;
    double scale;
    double width;
    double height;
    String projection;
    boolean colored;
    double price;
    String publisher;
    int year;
    boolean laminated;
    double thickness;
    String language;
    int detailLevel;
    String originCountry;
    boolean digitalAvailable;
    int stock;
    String format;
    double rating;

    MapData(String name, String type, String region, double scale,double width, double height, String projection,boolean colored, double price, String publisher,int year, boolean laminated, double thickness,String language, int detailLevel, String originCountry,boolean digitalAvailable, int stock, String format, double rating) {

        this.name = name;
        this.type = type;
        this.region = region;
        this.scale = scale;
        this.width = width;
        this.height = height;
        this.projection = projection;
        this.colored = colored;
        this.price = price;
        this.publisher = publisher;
        this.year = year;
        this.laminated = laminated;
        this.thickness = thickness;
        this.language = language;
        this.detailLevel = detailLevel;
        this.originCountry = originCountry;
        this.digitalAvailable = digitalAvailable;
        this.stock = stock;
        this.format = format;
        this.rating = rating;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Type: " + type);
        System.out.println("Region: " + region);
        System.out.println("Scale: " + scale);
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
        System.out.println("Projection: " + projection);
        System.out.println("Colored: " + colored);
        System.out.println("Price: " + price);
        System.out.println("Publisher: " + publisher);
        System.out.println("Year: " + year);
        System.out.println("Laminated: " + laminated);
        System.out.println("Thickness: " + thickness);
        System.out.println("Language: " + language);
        System.out.println("Detail Level: " + detailLevel);
        System.out.println("Origin Country: " + originCountry);
        System.out.println("Digital Available: " + digitalAvailable);
        System.out.println("Stock: " + stock);
        System.out.println("Format: " + format);
        System.out.println("Rating: " + rating);

    }
}