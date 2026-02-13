package ru.exedrive;

public abstract class Device {
    public Device(String id, boolean isOn) {
        this.id = id;
        this.isOn = isOn;
    }

    private String id;
    private boolean isOn;

    public abstract void on();

    public abstract void off();

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean isOn() {
        return isOn;
    }

    public void setOn(boolean on) {
        isOn = on;
    }
}
