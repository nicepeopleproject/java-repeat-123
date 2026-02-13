package ru.exedrive;

import java.util.ArrayList;
import java.util.List;

public class SmartHome {
    private List<Device> devices = new ArrayList();

    public void register(Device device) {
        if (device != null && device.isOn()) {
            devices.add(device);
        }
    }

    public void enableAllDevices() {
        for (Device device : devices) {
            device.on();
        }
    }

}
