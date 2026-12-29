// package Delivery_and_Shipment_Management_Analyzer;

public class Shipment {
    int shipmentId;
    String customerName;
    String city;
    String deliveryAgent;
    String status;
    double deliveryCharge;
    int deliveryDays;

    public Shipment(int shipmentId, String customerName, String city, String deliveryAgent, String status,
            double deliveryCharge, int deliveryDays) {
        this.shipmentId = shipmentId;
        this.customerName = customerName;
        this.city = city;
        this.deliveryAgent = deliveryAgent;
        this.status = status;
        this.deliveryCharge = deliveryCharge;
        this.deliveryDays = deliveryDays;
    }

    @Override
    public String toString() {
        return "Shipment [shipmentId=" + shipmentId + ", customerName=" + customerName + ", city=" + city
                + ", deliveryAgent=" + deliveryAgent + ", status=" + status + ", deliveryCharge=" + deliveryCharge
                + ", deliveryDays=" + deliveryDays + "]";
    }
}
