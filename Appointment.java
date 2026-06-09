public class Appointment {
    String patientName;
    Doctor doctor;
    String date;

    Appointment(String patientName, Doctor doctor, String date) {
        this.patientName = patientName;
        this.doctor = doctor;
        this.date = date;
    }
}