package ru.exedrive.devices;

import ru.exedrive.Device;

public class Bulb extends Device {
    public Bulb(String id, boolean isOn) {
        super(id, isOn);
    }

    @Override
    public void on() {
        if (!isOn()) {
            setOn(true);
            System.out.println("Ламочка включена");
        }
    }

    @Override
    public void off() {
        if (isOn())
            setOn(false);
            System.out.println("Ламочка выключена");
    }
}
