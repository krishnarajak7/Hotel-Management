public class Booking {
    private String customerName;
    private int roomNumber;
    private String type;

    public Booking(String customerName, int roomNumber, String type) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.type = type;
    }

    public String getCustomerName() { return customerName; }
    public int getRoomNumber() { return roomNumber; }
    public String getType() { return type; }

    public String toString() {
        return customerName + "," + roomNumber + "," + type;
    }
}
