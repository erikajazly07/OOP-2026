package activity7;
public class SmartDevice {

    private String deviceName;
    private boolean isOn;

    // Constructor (isOn always false)
    public SmartDevice(String deviceName) {
        this.deviceName = deviceName;
        this.isOn = false;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public boolean isOn() {
        return isOn;
    }

  
    public void togglePower() {
        isOn = !isOn;
    }

    public void displayStatus() {
        System.out.println(
                "Device: " + deviceName +
                " \nPower: " + (isOn ? "ON" : "OFF"));
    }
}
