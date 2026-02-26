class Patient {
    String name;
    String symptom;
    Patient(String name, String symptom) {
        this.name = name;
        this.symptom = symptom;
    }
    void sick() {
        System.out.println(name + " is feeling sick due to " + symptom);
    }
}