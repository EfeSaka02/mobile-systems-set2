package com.example.mobile_systems_set2;

public class Bulb {

    private boolean isOn; // We used private method for isOn and isBurned variables for other classes can't change the these variables like bulb. If I wrote public boolean our different other classes can change these variables
    private boolean isBurned;

    public void turnOn() {
        if (!isBurned) { // If the lamb is not burned the lamb will be open with isOn = true variable in below
            isOn = true;
        }
    }

    public void turnOff() {
        isOn = false; // isOn variable will be false and so the lamb will be turn off
    }
    public boolean isOn() {
        return isOn; // that's returns for isOn variable's value
    }

    public boolean isBurned() {
        return isBurned; // that's returns for isBurned variable's value
    }

    public void burn() { // That's method for burn and destroy the lamb. Anymore the lamb will not able to turn on
        isBurned = true; // the lamb is burned
        isOn = false; // And the lamb turns off
    }
}
