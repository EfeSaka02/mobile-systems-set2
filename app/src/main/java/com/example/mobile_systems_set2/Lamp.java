package com.example.mobile_systems_set2;

public class Lamp {
    private boolean isOn; // that's the private boolean method for changing another variable I mean other our classes can't change these variables if I wrote public probably other classes can change these variables
    private int intensity; // that's store the lamb intensity level
    private Bulb bulb; // that's representing the light bulb in the lamp

    public Lamp() {
        bulb = new Bulb(); // this method works if the new bulb created
    }

    public void turnOn() {
        if (!bulb.isBurned()) { // if the lamp didn't burn isOn = true will turn on the lamp you can see in below
            isOn = true;
            if (intensity == 0) { // if intesity equuals 0 I mean it didn't turn on intensity will be 1
                intensity = 1;
            }
            bulb.turnOn(); // And turn on the lamb
        }
    }

    public void turnOff() {
        isOn = false; // turn off the lamb
        intensity = 0;  // Set the intensity to 0
        bulb.turnOff(); // And bulb will be turn off
    }

    public void brighten() {
        if (!isOn) return; // if lamb is already turn off there's nothing to do so quit the method
        intensity++; // intenity level will be increased 1
        if (intensity > 10) { // if intensity level being upper the 10 burn method will be active so bulb burn
            bulb.burn();
            isOn = false; // the lamb will be turn off
            intensity = 0; // intensity level will be 0
        }
    }

    public void dim() { // This method reduces brightness of the lamb
        if (!isOn) return; // if the labm is off there's nothing to do
        intensity--; // indensity level reduces 1
        if (intensity == 0) { // if intensity level equals 0 the labm will be off and also bulb will be turn off
            isOn = false;
            bulb.turnOff();
        }
    }

    public boolean replaceBulb() { // this method replaces the bulb
        if (isOn) return false; // if you want to change the bulb while the bulb is on this code doesn't allow to replace the lamb and method will finish
        bulb = new Bulb(); // new bulb will be active and refresh it
        return true; // if the bulb replaced successfully method returns true
    }

    public boolean isOn() { // I wrote this method to checking if the bulb is on or off if the bulb is on it will return true
        return isOn;
    }

    public boolean isShining() { // This method checks the bulb's shining
        return isOn && intensity > 0 && bulb.isOn(); // if bulb is on and intensity level upper the 0 this method returns true if not returns false
    }

    public boolean isBulBurned() { // This method checks the bulb is burned or not
        return bulb.isBurned();
    }

    public int getIntensity() { // This method returns the bulb's current intensity I mean brightness
        return intensity;
    }
}



