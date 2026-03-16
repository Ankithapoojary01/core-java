class PaperExecutor {
    public static void main(String[] args) {

        Paper p1 = new Paper("Bond", "White", 29.7, 21.0, 80, "JK Paper", true, 250, "Smooth", 500, "A4", false, 0.1, "Printing", 95, "India", true, 200, "Matte", 2.0);
        Paper p2 = new Paper("Glossy", "White", 29.7, 21.0, 120, "HP", false, 450, "Shiny", 200, "A4", true, 0.15, "Photo", 98, "USA", false, 150, "Glossy", 2.5);
        Paper p3 = new Paper("Cardstock", "Cream", 30.0, 21.0, 200, "PaperOne", false, 600, "Thick", 100, "A4", false, 0.3, "Craft", 90, "Indonesia", false, 80, "Matte", 3.0);
        Paper p4 = new Paper("Newsprint", "Grey", 28.0, 20.0, 45, "LocalBrand", true, 100, "Rough", 300, "Custom", false, 0.08, "Newspaper", 70, "India", true, 500, "Rough", 1.5);
        Paper p5 = new Paper("Art Paper", "White", 29.7, 21.0, 150, "Camlin", false, 350, "Smooth", 250, "A4", false, 0.2, "Drawing", 92, "India", false, 120, "Matte", 2.2);
        Paper p6 = new Paper("Kraft", "Brown", 35.0, 25.0, 100, "EcoPack", true, 300, "Coarse", 150, "A3", false, 0.25, "Packaging", 85, "Germany", true, 220, "Natural", 3.5);
        Paper p7 = new Paper("Tracing", "Transparent", 29.7, 21.0, 90, "FaberCastell", false, 400, "Smooth", 100, "A4", false, 0.12, "Design", 88, "Germany", false, 75, "Glossy", 1.8);
        Paper p8 = new Paper("Photo Paper", "White", 29.7, 21.0, 180, "Epson", false, 550, "Glossy", 100, "A4", true, 0.22, "Photography", 99, "Japan", false, 60, "Glossy", 2.7);
        Paper p9 = new Paper("Recycled", "Off White", 29.7, 21.0, 70, "GreenPaper", true, 200, "Rough", 500, "A4", false, 0.1, "Printing", 80, "India", true, 300, "Matte", 2.1);
        Paper p10 = new Paper("Butter Paper", "Translucent", 25.0, 20.0, 60, "BakePro", false, 180, "Smooth", 200, "Custom", true, 0.09, "Baking", 85, "France", false, 140, "Soft", 1.6);

        p1.display();
        p2.display();
        p3.display();
        p4.display();
        p5.display();
        p6.display();
        p7.display();
        p8.display();
        p9.display();
        p10.display();
    }
}