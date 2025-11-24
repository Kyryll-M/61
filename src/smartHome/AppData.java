package smartHome;

import java.util.*;

public class AppData {

    public static final Map<Integer, Device> devices = new LinkedHashMap<>();
    public static final Map<Integer, User> users = new LinkedHashMap<>();

    public static void registerDevice(Device d) {
        devices.put(d.getDeviceID(), d);
    }

    public static void registerUser(User u) {
        users.put(u.getUserID(), u);
    }

    public static void printRegistrySummary() {
        System.out.println("\n=== AppData Summary ===");
        System.out.println("Users:");
        for (User u : users.values()) System.out.println(" - " + u);
        System.out.println("Devices:");
        for (Device d : devices.values()) d.displayInfo();
        System.out.println("=======================\n");
    }
}