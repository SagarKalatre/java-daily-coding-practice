// package Car_Rental_and_Fleet_Utilization_Analyzer;

public class Rental {
    int rentalId;
    String customerName;
    String vehicleType;
    String branch;
    String rentalStatus;
    int rentalDays;
    int dailyRate;
    int fuelCharge;

    public Rental(int rentalId, String customerName, String vehicleType, String branch, String rentalStatus,
            int rentalDays, int dailyRate, int fuelCharge) {
        this.rentalId = rentalId;
        this.customerName = customerName;
        this.vehicleType = vehicleType;
        this.branch = branch;
        this.rentalStatus = rentalStatus;
        this.rentalDays = rentalDays;
        this.dailyRate = dailyRate;
        this.fuelCharge = fuelCharge;
    }

    @Override
    public String toString() {
        return "Rental [rentalId=" + rentalId + ", customerName=" + customerName + ", vehicleType=" + vehicleType
                + ", branch=" + branch + ", rentalStatus=" + rentalStatus + ", rentalDays=" + rentalDays
                + ", dailyRate=" + dailyRate + ", fuelCharge=" + fuelCharge + "]";
    }
}