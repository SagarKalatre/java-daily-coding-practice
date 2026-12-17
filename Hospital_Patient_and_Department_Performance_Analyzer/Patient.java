// package Hospital_Patient_and_Department_Performance_Analyzer;

public class Patient {
    int id;
    String name;
    String department;
    String doctor;
    int billAmount;
    int treatmentDays;

    @Override
    public String toString() {
        return "Patient [id=" + id + ", name=" + name + ", department=" + department + ", doctor=" + doctor
                + ", billAmount=" + billAmount + ", treatmentDays=" + treatmentDays + "]";
    }

    public Patient(int id, String name, String department, String doctor, int billAmount, int treatmentDays) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.doctor = doctor;
        this.billAmount = billAmount;
        this.treatmentDays = treatmentDays;
    }
}
