package com.parcelflow.shipment;

public class Shipment {

    private Long shipmentId;
    private String trackingNumber;
    private String status;

    public Shipment(Long shipmentId,
                    String trackingNumber,
                    String status) {
        this.shipmentId = shipmentId;
        this.trackingNumber = trackingNumber;
        this.status = status;
    }

    public String getStatus() {
        return status;
    }
}
