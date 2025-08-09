public class Bus {
    private int busNo;
    private int capacity;
    private boolean airConditioner;

    public Bus(int busNo, int capacity, boolean airConditioner) {
        this.busNo = busNo;
        this.capacity = capacity;
        this.airConditioner = airConditioner;
    }

    public int getBusNo() {
        return busNo;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isAirConditioner() {
        return airConditioner;
    }

    public void displayInfo() {
        System.out.println("Bus No: " + busNo + " | Capacity: " + capacity + " | AC: " + airConditioner);
    }
}
