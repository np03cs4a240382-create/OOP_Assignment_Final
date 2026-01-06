public class Treatment {
    String type;

    public Treatment(String type) {
        this.type = type;
    }

    public void viewTreatmentDetails() {
        System.out.println("Treatment: " + type);
    }
}
