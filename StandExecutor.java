class StandExecutor {
    public static void main(String[] args) {

        Stand s1 = new Stand("TV Stand", "Wood", 120, 60, 50, "Brown", false, 5000, "Rectangle", 10, "HomeStyle", false, 20, "Living Room", 3, "India", false, 30, "Matte", 4.5);
        Stand s2 = new Stand("Laptop Stand", "Metal", 30, 25, 10, "Black", true, 1200, "Foldable", 5, "TechGear", true, 2, "Office", 1, "China", true, 100, "Glossy", 4.2);
        Stand s3 = new Stand("Plant Stand", "Bamboo", 80, 40, 20, "Natural", false, 2000, "Round", 7, "EcoHome", false, 5, "Garden", 4, "Vietnam", true, 50, "Natural", 4.6);
        Stand s4 = new Stand("Mic Stand", "Steel", 150, 30, 15, "Silver", true, 1800, "Adjustable", 6, "SoundPro", true, 6, "Studio", 1, "USA", true, 40, "Metallic", 4.3);
        Stand s5 = new Stand("Mobile Stand", "Plastic", 15, 10, 5, "Blue", true, 300, "Compact", 3, "GadgetHub", true, 0.5, "Desk", 1, "India", true, 200, "Matte", 4.0);
        Stand s6 = new Stand("Bookshelf Stand", "Wood", 180, 80, 100, "Dark Brown", false, 8000, "Rectangle", 12, "FurniWorld", false, 35, "Library", 5, "India", false, 20, "Polished", 4.7);
        Stand s7 = new Stand("Camera Stand", "Aluminum", 140, 50, 25, "Black", true, 3500, "Tripod", 8, "PhotoPro", true, 3, "Photography", 3, "Japan", true, 60, "Matte", 4.4);
        Stand s8 = new Stand("Speaker Stand", "Steel", 100, 45, 30, "Grey", false, 4000, "Square", 9, "AudioMax", false, 10, "Hall", 2, "Germany", false, 25, "Glossy", 4.1);
        Stand s9 = new Stand("Shoe Rack", "Plastic", 90, 60, 40, "White", true, 1500, "Rectangle", 5, "HomeEase", false, 7, "Entrance", 4, "India", true, 70, "Matte", 4.0);
        Stand s10 = new Stand("Display Stand", "Glass", 160, 70, 35, "Transparent", false, 9000, "Modern", 10, "ShowCase", false, 25, "Showroom", 3, "Italy", false, 15, "Glossy", 4.8);

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();
        s6.display();
        s7.display();
        s8.display();
        s9.display();
        s10.display();
    }
}