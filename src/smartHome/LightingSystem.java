package smartHome;


public class LightingSystem extends Device {
    private int brightnessLevel;
    private String colorTone;
    private boolean lightOn;

    public LightingSystem(String deviceName, int brightnessLevel, String colorTone) {
        super(deviceName);
        this.brightnessLevel = brightnessLevel;
        this.colorTone = colorTone;
        this.lightOn = false;
    }

    @Override
    public void turnOn() {
        lightOn = true;
        System.out.println(getDeviceName() + " світло увімкнено.");
    }

    @Override
    public void turnOff() {
        lightOn = false;
        System.out.println(getDeviceName() + " світло вимкнено.");
    }

    @Override
    public void displayInfo() {
        System.out.println("LightingSystem: " + getDeviceName()
                + ", Brightness: " + brightnessLevel + "%, Color: " + colorTone + ", On: " + lightOn);
    }
}