import java.util.ArrayList;
import java.util.Scanner;

public class HospitalSystem {

    static ArrayList<Doctor> doctors = new ArrayList<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        doctors.add(new Doctor(1, "Dr. Rao", "Cardiology"));
        doctors.add(new Doctor(2, "Dr. Smith", "General"));
        doctors.add(new Doctor(3, "Dr. Meena", "ENT"));

        int choice;

        do {
            System.out.println("\n1. View Doctors");
            System.out.println("2. Book Appointment");
            System.out.println("3. View Appointments");
            System.out.println("4. Exit");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> viewDoctors();
                case 2 -> bookAppointment();
                case 3 -> viewAppointments();
            }

        } while (choice != 4);
    }

    static void viewDoctors() {
        for (Doctor d : doctors) {
            System.out.println(d.id + ". " + d.name + " - " + d.specialization);
        }
    }

    static void bookAppointment() {
        String name = sc.nextLine();
        viewDoctors();
        int id = sc.nextInt();
        sc.nextLine();

        Doctor selected = null;

        for (Doctor d : doctors) {
            if (d.id == id) {
                selected = d;
            }
        }

        String date = sc.nextLine();

        appointments.add(new Appointment(name, selected, date));
    }

    static void viewAppointments() {
        for (Appointment a : appointments) {
            System.out.println(a.patientName + " " + a.doctor.name + " " + a.date);
        }
    }
}