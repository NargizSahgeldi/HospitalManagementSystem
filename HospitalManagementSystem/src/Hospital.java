import javax.print.Doc;
import java.util.Scanner;

public class Hospital {
    private Patient[] patients = new Patient[0];
    private Doctor[] doctors = new Doctor[0];
    private Appointment[] appointments = new Appointment[0];

    public Patient patientRegistration(Scanner sc) {
        System.out.println("Please input patient's name:");
        String patientName = sc.nextLine();

        System.out.println("Please input patient's age:");
        int patientAge = sc.nextInt();
        sc.nextLine();

        System.out.println("Please input patient's ID:");
        String patientID = sc.nextLine();

        System.out.println("Please input patient's diagnosis:");
        String diagnosis = sc.nextLine();

        Patient patient = new Patient(patientName, patientAge, patientID, diagnosis);
        return patient;
    }

    public void addPatient(Scanner sc) {
        System.out.println("How many patients would you like to add:");
        int patientCount = sc.nextInt();
        sc.nextLine();

        Patient[] newPatients = new Patient[patients.length + patientCount];

        for (int i = 0; i < patients.length; i++) {
            newPatients[i] = patients[i];
        }

        for (int i = patients.length; i < newPatients.length; i++) {
            newPatients[i] = patientRegistration(sc);

            System.out.println("Patient: " + newPatients[i].getName() + " with ID number: " + newPatients[i].getID() +
                    " successfully added");

        }
        this.patients = newPatients;
    }

    public Patient foundPatientByID(Scanner sc) {
        System.out.println("Please input patient's ID you want to find:");
        String inputPatientID = sc.nextLine();

        boolean foundPatient = false;

        for (int i = 0; i < patients.length; i++) {
            if (inputPatientID.equals(patients[i].getID())) {
                foundPatient = true;
                return patients[i];
            }
        }
        return null;
    }

    public Doctor doctorRegistration(Scanner sc) {
        System.out.println("Please input doctor's name:");
        String doctorName = sc.nextLine();

        System.out.println("Please input doctor's age:");
        int doctorAge = sc.nextInt();
        sc.nextLine();

        System.out.println("Please input doctor's ID:");
        String doctorID = sc.nextLine();

        System.out.println("Please input doctor's specialization:");
        String specialization = sc.nextLine();

        Doctor doctor = new Doctor(doctorName, doctorAge, doctorID, specialization);
        return doctor;
    }

    public void addDoctor(Scanner sc) {
        System.out.println("How many doctors would you like to add:");
        int doctorCount = sc.nextInt();
        sc.nextLine();

        Doctor[] newDoctors = new Doctor[doctors.length + doctorCount];

        for (int i = 0; i < doctors.length; i++) {
            newDoctors[i] = doctors[i];
        }

        for (int i = doctors.length; i < newDoctors.length; i++) {
            newDoctors[i] = doctorRegistration(sc);
        }
        this.doctors = newDoctors;
    }

    public Doctor foundDoctorByID(Scanner sc) {
        System.out.println("Please input doctor's ID you want to find:");
        String doctorID = sc.nextLine();

        boolean foundDoctor = false;

        for (int i = 0; i < doctors.length; i++) {
            if (doctorID.equals(doctors[i].getID())) {
                foundDoctor = true;
                return doctors[i];
            }
        }
        return null;
    }

    public void foundAndDisplayDoctorBySpecialization(Scanner sc) {
        System.out.println("Which specialization of doctor would you like to find:");
        String specialization = sc.nextLine();

        boolean foundDoctorBySpecialization = false;

        for (int i = 0; i < doctors.length; i++) {
            if (specialization.equals(doctors[i].getSpecialization())) {
                System.out.println(doctors[i] + " ");
            }
        }
        if (!foundDoctorBySpecialization) {
            System.out.println("Doctor in this specialization couldn't find");
        }
    }

    public void makeAnAppointment() {

    }
}


