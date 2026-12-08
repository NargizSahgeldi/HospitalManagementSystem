import javax.print.Doc;
import java.util.Scanner;

public class Hospital {
    private Patient [] patients = new Patient[0];
    private Doctor [] doctors = new Doctor[0];
    private Appointment [] appointments = new Appointment[0];

    public Patient patientRegistration(Scanner sc){
        System.out.println("Please input patient's name:");
        String patientName = sc.nextLine();

        System.out.println("Please input patient's age:");
        int patientAge = sc.nextInt();
        sc.nextLine();

        System.out.println("Please input patient's ID:");
        String patientID = sc.nextLine();

        System.out.println("Please input patient's diagnosis:");
        String diagnosis = sc.nextLine();

        Patient patient = new Patient(patientName,patientAge,patientID,diagnosis);
        return patient;
    }

    public void addPatient(Scanner sc){
        System.out.println("How many patients would you like to add:");
        int patientCount = sc.nextInt();

        Patient [] newPatients = new Patient[ patients.length + patientCount];

        for (int i = 0; i < patients.length; i++){
            newPatients[i] = patients[i];
        }

        for (int i = patients.length; i < newPatients.length; i++){
            newPatients[i] = patientRegistration(sc);

            System.out.println("Patient: " + newPatients[i].getName() + " with ID number: " + newPatients[i].getID() +
                    " successfully added");

        }
        this.patients = newPatients;
    }

    public Patient foundPatientByID(Scanner sc){
        System.out.println("Please input patient's ID:");
        String inputPatientID = sc.nextLine();

        boolean foundPatient = false;

        for (int i = 0; i < patients.length; i++){
            if(inputPatientID.equals(patients[i].getID())){
                foundPatient = true;
                return patients[i];
            }
        }
        return null;
    }

    public Doctor doctorRegistration(Scanner sc){
        
    }
}


