package smartHome;


public class User {
    private static int nextUserId = 1;
    private final int userID;
    private final String name;

    public User(String name) {
        this.userID = nextUserId++;
        this.name = name;
    }

    public int getUserID() { return userID; }
    public String getName() { return name; }

    public void showUserInfo() {
        System.out.println("Користувач: " + name + " (id=" + userID + ")");
    }

    public void useDevice(Device d) {
        System.out.println(name + " використовує " + d.getDeviceName());
        d.turnOn();
        d.displayInfo();
        d.turnOff();
    }

    @Override
    public String toString() {
        return "User{id=" + userID + ", name='" + name + "'}";
    }
}