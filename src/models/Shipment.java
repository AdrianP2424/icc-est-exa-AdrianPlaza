package models;

public class Shipment {
  private String trackingCode;
  private String recipient;
  private PackageDimensions dimesions;
  private int priority;
  public Shipment(String trackingCode, String recipient, PackageDimensions dimesions, int priority) {
    this.trackingCode = trackingCode;
    this.recipient = recipient;
    this.dimesions = dimesions;
    this.priority = priority;
  }
  public String getTrackingCode() {
    return trackingCode;
  }
  public String getRecipient() {
    return recipient;
  }
  public PackageDimensions getDimesions() {
    return dimesions;
  }
  public int getPriority() {
    return priority;
  }
  @Override
  public String toString() {
    return "Shipment [trackingCode=" + trackingCode + ", recipient=" + recipient + ", dimesions=" + dimesions
        + ", priority=" + priority + "]";
  }
  

  
  
}
