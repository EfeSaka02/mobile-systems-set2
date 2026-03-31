package com.example.mobile_systems_set2;

// Course: Introduction to Mobile Systems
// Lab: Set 2
// Student Name: Efe Saka
// Student ID: 55934

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button buttonRunTests = findViewById(R.id.buttonRunTests); // That connects the button in XML
        TextView textViewResults = findViewById(R.id.textViewResults); // That connects the text space to code

        buttonRunTests.setOnClickListener(v -> { // That works when clicking the button
            StringBuilder results = new StringBuilder(); // That collects the test results

            // Test 1: Turn lamp on and off
            Lamp lamp = new Lamp(); // Creates the new lamp object and bulb creating automatically
            lamp.turnOn(); // Opens the lamb so intensity will be 1
            results.append(lamp.isOn() ? "PASS" : "FAIL").append(" Test 1: Turn lamp on\n"); // If lap is on so that writes the if test return true it'd write pass if not it'll be false so it'd write fail
            lamp.turnOff(); // it'd is on false so intesity equals 0 and it calls the bulb.turnOff()
            results.append(!lamp.isOn() ? "PASS" : "FAIL").append(" Test 2: Turn lamp off\n"); // Again if lamp.is on return ture the test will be pass and if not it will return false so it'd be Fail

            // Test 2: Brighten to 10
            lamp.turnOn(); // Again the lamp turn on again and intensity equals 1
            for (int i = 0; i < 9; i++) lamp.brighten(); // 9 times brighten and intensity level 1 so they're adding and equals 10
            results.append(lamp.getIntensity() == 10 ? "PASS" : "FAIL").append(" Test 3: Brighten to 10\n"); // If intensity 10 it'd write pass

            // Test 3: Brighten above 10 → bulb burns → lamp turns off
            lamp.brighten(); // If intensity level upper than 10 bulb burns and lamb goes out
            results.append(!lamp.isOn() && lamp.isBulBurned() ? "PASS" : "FAIL").append(" Test 4: Brighten above 10 burns bulb\n"); // If the lamb off and bulb burned it'd write pass

            // Test 4: Replace bulb, then dim to 0
            lamp.replaceBulb(); // That replaces the lamb
            lamp.turnOn(); // Turns on the lamb
            while (lamp.getIntensity() > 1) lamp.dim(); // While intensity level 1 calling dim method
            lamp.dim(); // Last dim intensity level will be 0 and the lamb goes out and bulb goes out
            results.append(!lamp.isOn() ? "PASS" : "FAIL").append(" Test 5: Dim to 0 turns lamp off\n"); // If the lamb off it'd write Pass

            // Test 5: Replace bulb while lamp is off
            boolean replaced = lamp.replaceBulb(); // If the lamb is off creating new Bulb and returns true
            results.append(replaced ? "PASS" : "FAIL").append(" Test 6: Replace bulb while off\n"); // If returns true it'd write pass

            // Test 6: Replace bulb while lamp is on
            lamp.turnOn(); // turn on the lamb
            boolean replacedWhileOn = lamp.replaceBulb(); // If the lamb is on it returns false and it won't replace the bulb
            results.append(!replacedWhileOn ? "PASS" : "FAIL").append(" Test 7: Replace bulb while on fails\n"); // if returns false it'd write pass

            // Test 7: Turn on lamp with burned bulb
            lamp.turnOff(); // The lamb turn off
            lamp.replaceBulb(); // Replaces the bulb
            lamp.turnOn(); // Turns on the lamb
            for (int i = 0; i < 10; i++) lamp.brighten(); // Until the 10 brighten the light bulb and lamb goes out
            lamp.turnOn(); // Wrong bulb it won't turn on and the lamb not turn on
            results.append(!lamp.isShining() ? "PASS" : "FAIL").append(" Test 8: Burned bulb produces no light\n"); // if isShining method false it'd write pass

            textViewResults.setText(results.toString()); // That prints the all result to the screen
        });
    }
}