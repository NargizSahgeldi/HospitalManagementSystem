import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Hospital hospital = new Hospital();
        hospital.addPatient(sc);
        hospital.addDoctor(sc);
        hospital.makeAnAppointment(sc);
    }
}
