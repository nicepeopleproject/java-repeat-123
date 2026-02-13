package ru.exedrive;

import ru.exedrive.devices.Bulb;
import ru.exedrive.devices.Socket;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Device bulb1 = new Bulb("bulb1", true);
        Device bulb2 = new Bulb("bulb2", false);
        Device bulb3 = new Bulb("bulb3", false);

        Socket socket1 = new Socket("socket1", true);
        Socket socket2 = new Socket("socket2", true);
        Socket socket3 = new Socket("socket3", true);
        Socket socket4 = new Socket("socket4", false);

        SmartHome smartHome = new SmartHome();

        smartHome.register(bulb1);
        smartHome.register(bulb2);
        smartHome.register(bulb3);

        smartHome.register(socket1);
        smartHome.register(socket2);
        smartHome.register(socket3);
        smartHome.register(socket4);

        smartHome.register(null);
        System.out.println("------------");
        bulb1.off();
        socket1.off();
        smartHome.enableAllDevices();


    }
}