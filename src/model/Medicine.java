package model;

public class Medicine {

    private String medicineName;
    private int quantity;

    public Medicine(String medicineName, int quantity) {
        if (medicineName == null || medicineName.trim().isEmpty()) {
            throw new IllegalArgumentException("Medicine name cannot be empty");
        }
        this.medicineName = medicineName.trim();
        updateStock(quantity);
    }

    public String getMedicineName() {
        return medicineName;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isAvailable() {
        return quantity > 0;
    }

    public void checkStock() {
        if (isAvailable()) {
            System.out.println(medicineName + ": Available (" + quantity + ")");
        } else {
            System.out.println(medicineName + ": Unavailable");
        }
    }

    public void updateStock(int newQuantity) {
        if (newQuantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        quantity = newQuantity;
    }
}
