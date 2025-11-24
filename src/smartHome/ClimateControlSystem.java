package smartHome;

public class ClimateControlSystem extends Device {
    private double temperature;
    private double humidity;
    private String mode;

    public ClimateControlSystem(String deviceName, double temperature, double humidity, String mode) {
        super(deviceName);
        this.temperature = temperature;
        this.humidity = humidity;
        this.mode = mode;
    }

    public void setTemperature(double temperature) { this.temperature = temperature; }
    public void setMode(String mode) { this.mode = mode; }

    @Override
    public void turnOn() {
        System.out.println(getDeviceName() + " клімат-система запущена в режимі " + mode);
    }

    @Override
    public void turnOff() {
        System.out.println(getDeviceName() + " вимкнена.");
    }

    @Override
    public void displayInfo() {
        System.out.println("ClimateControlSystem: " + getDeviceName()
                + ", Temp: " + temperature + "°C, Humidity: " + humidity + "%, Mode: " + mode);
    }
}