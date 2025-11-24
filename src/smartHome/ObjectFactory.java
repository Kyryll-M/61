package smartHome;

public class ObjectFactory {

    public static Appliance createAppliance(String deviceName, String workMode) {
        Appliance a = new Appliance(deviceName, workMode);
        AppData.registerDevice(a);
        System.out.println("ObjectFactory: создан Appliance id=" + a.getDeviceID());
        return a;
    }

    public static LightingSystem createLighting(String deviceName, int brightness, String colorTone) {
        LightingSystem l = new LightingSystem(deviceName, brightness, colorTone);
        AppData.registerDevice(l);
        System.out.println("ObjectFactory: создан LightingSystem id=" + l.getDeviceID());
        return l;
    }

    public static ClimateControlSystem createClimate(String deviceName, double temp, double humidity, String mode) {
        ClimateControlSystem c = new ClimateControlSystem(deviceName, temp, humidity, mode);
        AppData.registerDevice(c);
        System.out.println("ObjectFactory: создан ClimateControlSystem id=" + c.getDeviceID());
        return c;
    }

    public static SecurityDevice createSecurityDevice(String deviceName) {
        SecurityDevice sd = new SecurityDevice(deviceName);
        AppData.registerDevice(sd);
        System.out.println("ObjectFactory: создан SecurityDevice id=" + sd.getDeviceID());
        return sd;
    }

    public static SensorNetwork createSensor(String deviceName, String sensorType) {
        SensorNetwork s = new SensorNetwork(deviceName, sensorType);
        AppData.registerDevice(s);
        System.out.println("ObjectFactory: создан SensorNetwork id=" + s.getDeviceID());
        return s;
    }
}