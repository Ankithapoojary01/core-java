class OrganExecutor {
    public static void main(String[] args) {

        Organ o1 = new Organ("Heart", "Vital", "Circulatory", 300, 12, 9, 6, "Red", false, true, 3000, false, 250, 500, "Pumps blood throughout body", 70, true, "Human", true, 10);
        Organ o2 = new Organ("Liver", "Vital", "Digestive", 1500, 20, 15, 10, "Brown", false, true, 4000, true, 200, 450, "Detoxifies blood and metabolizes nutrients", 70, true, "Human", true, 9.5);
        Organ o3 = new Organ("Kidney", "Vital", "Urinary", 150, 12, 6, 3, "Red-Brown", true, true, 2000, true, 180, 400, "Filters waste from blood", 70, true, "Human", true, 9.0);
        Organ o4 = new Organ("Lung", "Vital", "Respiratory", 1000, 25, 15, 8, "Pink", true, true, 3500, true, 220, 500, "Gas exchange for respiration", 70, true, "Human", true, 9.2);
        Organ o5 = new Organ("Brain", "Vital", "Nervous", 1400, 16, 12, 10, "Grey", false, false, 86000, false, 50, 750, "Controls body functions and cognition", 70, true, "Human", true, 10);
        Organ o6 = new Organ("Spleen", "Non-Vital", "Immune", 150, 12, 7, 4, "Purple", false, true, 2000, true, 100, 300, "Filters blood and fights infections", 70, true, "Human", false, 8.0);
        Organ o7 = new Organ("Pancreas", "Vital", "Digestive", 90, 15, 5, 3, "Pink", false, true, 1500, true, 120, 350, "Produces insulin and digestive enzymes", 70, true, "Human", true, 9.0);
        Organ o8 = new Organ("Stomach", "Non-Vital", "Digestive", 1000, 25, 18, 12, "Pink", false, true, 5000, true, 150, 400, "Breaks down food and absorbs nutrients", 70, true, "Human", false, 8.5);
        Organ o9 = new Organ("Bladder", "Non-Vital", "Urinary", 50, 10, 7, 5, "Pink", false, true, 800, true, 50, 200, "Stores and expels urine", 70, false, "Human", false, 7.5);
        Organ o10 = new Organ("Appendix", "Non-Vital", "Digestive", 10, 9, 3, 2, "Pink", false, false, 100, false, 10, 50, "Minimal digestive function", 70, true, "Human", false, 6.0);

        o1.display();
        o2.display();
        o3.display();
        o4.display();
        o5.display();
        o6.display();
        o7.display();
        o8.display();
        o9.display();
        o10.display();
    }
}