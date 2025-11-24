package smartHome;

public class Main {
    public static void main(String[] args) {


        User user = new User("Кіріл");
        AppData.registerUser(user);
        CentralController controller = new CentralController(100, "v2.0", "Wi-Fi");

        Device tv = ObjectFactory.createAppliance("Телевізор", "HD");
        Device light = ObjectFactory.createLighting("Світильник", 75, "Теплий");
        Device climate = ObjectFactory.createClimate("Кондиціонер", 22.5, 40, "Авто");
        Device security = ObjectFactory.createSecurityDevice("Система безпеки");
        Device sensor = ObjectFactory.createSensor("Датчик руху", "Руху");

        System.out.println("\n=== Демонстрація поліморфізму (через Device) ===");
        controller.manageDevice(tv);
        controller.manageDevice(light);
        controller.manageDevice(climate);

        System.out.println("\n=== Користувач взаємодіє через Device ===");
        user.useDevice(sensor);

        System.out.println("\n=== Порівняння викликів через конкретний та абстрактний типи ===");
        Appliance a = (Appliance) tv;
        System.out.println("-- Виклик через конкретний тип (Appliance) --");
        a.turnOn();
        a.turnOff();

        System.out.println("-- Виклик через абстрактний тип (Device) --");
        Device dRef = a;
        dRef.turnOn();
        dRef.turnOff();

        AppData.printRegistrySummary();

        Device.logStatic("Main.complete");
    }
}