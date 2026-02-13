package ru.exedrive.devices;

import ru.exedrive.Device;


public class Socket extends Device {
    public Socket(String id, boolean isOn) {
        super(id, isOn);
    }

    @Override
    public void on() {
        if (!isOn()) {
            setOn(true);
            System.out.println("Розетка включена");
        }
    }

    @Override
    public void off() {
        if (isOn())
            setOn(false);
            System.out.println("Розетка выключена");

    }
}
