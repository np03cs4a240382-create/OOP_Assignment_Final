public class Doctor extends Person {
    public Doctor(String name, int age) {
        super(name, age);
    }

    public void prescribeTreatment(Patient patient, Treatment treatment) {
        System.out.println("Doctor " + name + " prescribed " + treatment.type + " to " + patient.name);
    }
}
