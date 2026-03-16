class WallDesignExecutor {
    public static void main(String[] args) {

        WallDesign d1 = new WallDesign("PVC", "Classic Floral", 0.50, 9.5, 40, "#ABCDEF", true, 50.0, "Soft", 8, "DecoHome", true, 0.2, "Hall", 50, "India", true, 90, "Matte", 1.0);
        WallDesign d2 = new WallDesign("Paper", "Lines", 0.55, 10.5, 35, "#123456", false, 30.0, "Flat", 6, "StyleWalls", false, 0.15, "Bedroom", 10, "UK", true, 150, "Glossy", 0.9);
        WallDesign d3 = new WallDesign("Fabric", "Rose Print", 0.65, 11.0, 25, "#FFAAAA", true, 70.0, "Cloth", 10, "LuxuryDecor", true, 0.3, "Dining", 60, "Italy", true, 60, "Velvet", 1.4);
        WallDesign d4 = new WallDesign("Wood", "Nature Look", 0.90, 6.0, 20, "#C19A6B", false, 110.0, "Rough", 9, "EcoLiving", false, 0.5, "Office", 0, "Japan", true, 20, "Natural", 2.1);
        WallDesign d5 = new WallDesign("Metal", "Modern Art", 0.60, 10.0, 15, "#CCCCCC", true, 95.0, "Shiny", 7, "UrbanWalls", true, 0.2, "Lounge", 30, "Germany", false, 45, "Glossy", 1.3);
        WallDesign d6 = new WallDesign("Vinyl", "Brick Style", 0.53, 10.0, 80, "#A52A2A", true, 40.0, "3D", 12, "BuildPro", true, 0.25, "Kitchen", 45, "China", false, 200, "Matte", 1.7);
        WallDesign d7 = new WallDesign("Silk", "Royal Pattern", 0.52, 10.0, 10, "#800000", false, 160.0, "Smooth", 6, "RoyalTouch", false, 0.4, "Suite", 70, "France", false, 12, "Silky", 2.0);
        WallDesign d8 = new WallDesign("Bamboo", "Eco Lines", 0.88, 7.0, 30, "#F5F5DC", false, 90.0, "Ribbed", 11, "GreenWall", false, 0.45, "Studio", 0, "Vietnam", true, 35, "Natural", 2.3);
        WallDesign d9 = new WallDesign("Foil", "Abstract Shine", 1.00, 14.0, 50, "#40E0D0", true, 120.0, "Grainy", 10, "ShineDecor", true, 0.3, "Corridor", 35, "Belgium", true, 75, "Semi-Gloss", 2.8);
        WallDesign d10 = new WallDesign("Paper", "Dots", 0.53, 10.0, 45, "#FFFF99", false, 22.0, "Plain", 5, "KidsDecor", true, 0.12, "Kids Room", 15, "USA", true, 110, "Matte", 0.8);

        d1.showDetails();
        d2.showDetails();
        d3.showDetails();
        d4.showDetails();
        d5.showDetails();
        d6.showDetails();
        d7.showDetails();
        d8.showDetails();
        d9.showDetails();
        d10.showDetails();
    }
}