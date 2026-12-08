public class Patient extends Person {
    private String diagnosis;

    public Patient(String name,int age,String ID,String diagnosis){
        super(name,age,ID);
        this.diagnosis = diagnosis;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    @Override
    public String toString() {
        return super.toString() + " diagnosis: " + diagnosis;
    }
}
