package HospitalManagement;

public class Appointement {

    int patientId;
    int doctorId;
    String date;

    public Appointement(int patientId, int doctorId, String date) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
    }

    public void display() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Appointment Date: " + date);
        System.out.println("----------------------------");
    }
}
