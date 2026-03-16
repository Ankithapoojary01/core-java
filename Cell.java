class Cell {
    String cellType; 
    String organism; 
    double sizeMicrometer;
    int organellesCount;
    boolean nucleusPresent;
    boolean mitochondriaPresent;
    boolean chloroplastPresent;
    boolean cellWallPresent;
    boolean cellMembranePresent;
    String dnaType; 
    double lifespanDays;
    double replicationRatePerDay;
    boolean stemCell;
    boolean cancerous;
    String functionDescription;
    String cytoplasmColor;
    boolean mobile;
    boolean sensory;
    int chromosomeCount;
    String tissueType;

    Cell(String cellType, String organism, double sizeMicrometer, int organellesCount,
         boolean nucleusPresent, boolean mitochondriaPresent, boolean chloroplastPresent,
         boolean cellWallPresent, boolean cellMembranePresent, String dnaType, double lifespanDays,
         double replicationRatePerDay, boolean stemCell, boolean cancerous, String functionDescription,
         String cytoplasmColor, boolean mobile, boolean sensory, int chromosomeCount, String tissueType) {

        this.cellType = cellType;
        this.organism = organism;
        this.sizeMicrometer = sizeMicrometer;
        this.organellesCount = organellesCount;
        this.nucleusPresent = nucleusPresent;
        this.mitochondriaPresent = mitochondriaPresent;
        this.chloroplastPresent = chloroplastPresent;
        this.cellWallPresent = cellWallPresent;
        this.cellMembranePresent = cellMembranePresent;
        this.dnaType = dnaType;
        this.lifespanDays = lifespanDays;
        this.replicationRatePerDay = replicationRatePerDay;
        this.stemCell = stemCell;
        this.cancerous = cancerous;
        this.functionDescription = functionDescription;
        this.cytoplasmColor = cytoplasmColor;
        this.mobile = mobile;
        this.sensory = sensory;
        this.chromosomeCount = chromosomeCount;
        this.tissueType = tissueType;
    }

    void display() {
        System.out.println("Cell Type: " + cellType);
        System.out.println("Organism: " + organism);
        System.out.println("Size (µm): " + sizeMicrometer);
        System.out.println("Organelles Count: " + organellesCount);
        System.out.println("Nucleus Present: " + nucleusPresent);
        System.out.println("Mitochondria Present: " + mitochondriaPresent);
        System.out.println("Chloroplast Present: " + chloroplastPresent);
        System.out.println("Cell Wall Present: " + cellWallPresent);
        System.out.println("Cell Membrane Present: " + cellMembranePresent);
        System.out.println("DNA Type: " + dnaType);
        System.out.println("Lifespan (Days): " + lifespanDays);
        System.out.println("Replication Rate/Day: " + replicationRatePerDay);
        System.out.println("Stem Cell: " + stemCell);
        System.out.println("Cancerous: " + cancerous);
        System.out.println("Function: " + functionDescription);
        System.out.println("Cytoplasm Color: " + cytoplasmColor);
        System.out.println("Mobile: " + mobile);
        System.out.println("Sensory: " + sensory);
        System.out.println("Chromosome Count: " + chromosomeCount);
        System.out.println("Tissue Type: " + tissueType);

    }
}