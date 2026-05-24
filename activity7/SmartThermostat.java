package activity7;
public class SmartThermostat extends SmartDevice {

    private double temperature;

    public SmartThermostat(String deviceName) {
        super(deviceName);
    }

    public void setTemperature(double temp) {

        temperature = temp;

        if (temp > 30) {
            System.out.println("Warning: Temperature above 30°C");
        }
    }

    @Override
    public void displayStatus() {
        super.displayStatus();
        System.out.println("Temperature: " + temperature + "°C");
    }
}
