public class Doctor extends Person{
    private String specialization;

    public Doctor(String name,int age,String ID, String specialization){
        super(name,age,ID);
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public String toString() {
        return super.toString() + " doctor's specialization:" + specialization ;
    }
}
