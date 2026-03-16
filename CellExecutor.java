class CellExecutor {
    public static void main(String[] args) {

        Cell c1 = new Cell("Neuron", "Human", 10, 100, true, true, false, false, true, "Linear", 365, 1, false, false, "Transmit nerve impulses", "Transparent", true, true, 46, "Nervous");
        Cell c2 = new Cell("Muscle Cell", "Human", 50, 200, true, true, false, false, true, "Linear", 1000, 0.5, false, false, "Contract muscles", "Pink", true, false, 46, "Muscle");
        Cell c3 = new Cell("Epithelial Cell", "Human", 20, 50, true, true, false, false, true, "Linear", 365, 2, false, false, "Protects surfaces", "Transparent", false, false, 46, "Epithelial");
        Cell c4 = new Cell("Stem Cell", "Human", 15, 60, true, true, false, false, true, "Linear", 730, 3, true, false, "Differentiate into other cells", "Transparent", false, false, 46, "Connective");
        Cell c5 = new Cell("Red Blood Cell", "Human", 7, 0, false, false, false, false, true, "None", 120, 0, false, false, "Carry oxygen", "Red", true, false, 0, "Blood");
        Cell c6 = new Cell("White Blood Cell", "Human", 12, 50, true, true, false, false, true, "Linear", 365, 1, false, false, "Fight infections", "White", true, true, 46, "Blood");
        Cell c7 = new Cell("Chloroplast Cell", "Plant", 30, 80, true, true, true, true, true, "Circular", 730, 1, false, false, "Photosynthesis", "Green", false, false, 48, "Leaf");
        Cell c8 = new Cell("Pancreatic Cell", "Human", 25, 70, true, true, false, false, true, "Linear", 365, 1, false, false, "Secrete insulin", "Transparent", false, false, 46, "Endocrine");
        Cell c9 = new Cell("Bone Cell", "Human", 20, 60, true, true, false, false, true, "Linear", 2000, 0.2, false, false, "Maintain bone structure", "Transparent", false, false, 46, "Bone");
        Cell c10 = new Cell("Skin Cell", "Human", 15, 40, true, true, false, false, true, "Linear", 30, 5, false, false, "Protect body from pathogens", "Transparent", false, false, 46, "Epithelial");

        c1.display();
        c2.display();
        c3.display();
        c4.display();
        c5.display();
        c6.display();
        c7.display();
        c8.display();
        c9.display();
        c10.display();
    }
}