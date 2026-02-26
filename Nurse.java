class Nurse {
    void basicCheck(String patientName, String symptom, int bp, boolean sugar) {
        System.out.println("Nurse is checking patient: " + patientName);
        System.out.println("Symptom: " + symptom);
        System.out.println("Blood Pressure: " + bp);
        System.out.println("Sugar Level Issue: " + (sugar ? "Yes" : "No"));
    }
}