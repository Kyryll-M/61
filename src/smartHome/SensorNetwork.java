package smartHome;

public class SensorNetwork extends SecurityDevice {
    private String sensorType;

    public SensorNetwork(String deviceName, String sensorType) {
        super(deviceName);
        this.sensorType = sensorType;
    }

    @Override
    public void displayInfo() {
        System.out.println("SensorNetwork: " + getDeviceName() + ", Type: " + sensorType + ", Active: " + isActive());
    }
}