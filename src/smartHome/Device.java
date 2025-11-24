package smartHome;


public abstract class Device {
    private static int nextId = 1;
    protected final int deviceID;
    protected final String deviceName;

    public Device(String deviceName) {
        this.deviceID = nextId++;
        this.deviceName = deviceName;
    }

    protected int getDeviceID() { return deviceID; }
    protected String getDeviceName() { return deviceName; }

    public static void logStatic(String methodName) {
        System.out.println("Device.static: вызван метод -> " + methodName);
    }


    public abstract void turnOn();
    public abstract void turnOff();
    public abstract void displayInfo();

    @Override
    public String toString() {
        return "Device{id=" + deviceID + ", name='" + deviceName + "'}";
    }
}