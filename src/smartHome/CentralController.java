package smartHome;


public class CentralController {
    private int controllerID;
    private String osVersion;
    private String connectionInterfaces;

    public CentralController(int controllerID, String osVersion, String connectionInterfaces) {
        this.controllerID = controllerID;
        this.osVersion = osVersion;
        this.connectionInterfaces = connectionInterfaces;
    }

    public void syncDevices() {
        Device.logStatic("CentralController.syncDevices");
        System.out.println("Синхронізація пристроїв...");
    }

    public void manageDevice(Device device) {
        System.out.println("CentralController: керування пристроєм " + device.getDeviceName());
        device.turnOn();
        device.displayInfo();
        device.turnOff();
    }

    @Override
    public String toString() {
        return "CentralController{" + "controllerID=" + controllerID + ", osVersion='" + osVersion + '\'' + ", interfaces='" + connectionInterfaces + '\'' + '}';
    }
}