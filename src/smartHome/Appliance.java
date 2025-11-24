package smartHome;


public class Appliance extends Device {
    private String workMode;

    public Appliance(int idDummy, String deviceName, String workMode) {
        super(deviceName); // deviceID генерируется в базовом классе
        this.workMode = workMode;
    }

    public Appliance(String deviceName, String workMode) {
        super(deviceName);
        this.workMode = workMode;
    }

    public void setWorkMode(String workMode) { this.workMode = workMode; }

    @Override
    public void turnOn() {
        Device.logStatic("Appliance.turnOn");
        System.out.println(getDeviceName() + " увімкнено у режимі " + workMode);
    }

    @Override
    public void turnOff() {
        System.out.println(getDeviceName() + " вимкнено.");
    }

    @Override
    public void displayInfo() {
        System.out.println("Appliance: " + getDeviceName() + ", Mode: " + workMode);
    }
}