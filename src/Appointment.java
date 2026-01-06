public class Appointment {
    String date;
    String time;

    public Appointment(String date, String time) {
        this.date = date;
        this.time = time;
    }

    public void viewAppointmentDetails() {
        System.out.println("Appointment on " + date + " at " + time);
    }
}
