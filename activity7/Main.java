package activity7;
import java.util.*;
public class Main {

    public static void main(String[] args) {

        // SmartLight
        SmartLight livingRoomLight = new SmartLight("Living Room Light");
        livingRoomLight.setBrightness(80);
        livingRoomLight.togglePower();
        livingRoomLight.setBrightness(80);

        // Thermostat
        SmartThermostat thermostat = new SmartThermostat("Home Thermostat");
        thermostat.togglePower();
        thermostat.setTemperature(32);

        List<SmartDevice> devices = new ArrayList<>();
        devices.add(livingRoomLight);
        devices.add(thermostat);

        // Loop through devices
        for (SmartDevice d : devices) {
            d.displayStatus();
            System.out.println();
        }
    }
}


