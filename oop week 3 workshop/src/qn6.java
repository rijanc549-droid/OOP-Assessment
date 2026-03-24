
public class qn6 {
    boolean isOn;

    qn6() {
        isOn = false;
    }

    void turnOn() {
        isOn = true;
        System.out.println("Lamp is ON: " + isOn);
    }

    void turnOff() {
        isOn = false;
        System.out.println("Lamp is OFF: " + isOn);
    }

    public static void main(String[] args) {
        qn6 lamp1 = new qn6();
        lamp1.turnOn();
        lamp1.turnOff();
    }
}
