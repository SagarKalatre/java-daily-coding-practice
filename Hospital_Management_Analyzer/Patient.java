// package Hospital_Management_Analyzer;

public class Patient {
    int patientId;
    String patientName;
    String department;
    String doctorName;
    double billAmount;
    int treatmentDays;

    public Patient(int patientId, String patientName, String department, String doctorName, double billAmount,
            int treatmentDays) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.department = department;
        this.doctorName = doctorName;
        this.billAmount = billAmount;
        this.treatmentDays = treatmentDays;
    }

    @Override
    public String toString() {
        return "Patient [patientId=" + patientId + ", patientName=" + patientName + ", department=" + department
                + ", doctorName=" + doctorName + ", billAmount=" + billAmount + ", treatmentDays=" + treatmentDays
                + "]";
    }
}
