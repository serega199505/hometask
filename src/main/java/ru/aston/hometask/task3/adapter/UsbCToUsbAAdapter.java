package ru.aston.hometask.task3.adapter;

public class UsbCToUsbAAdapter implements UsbC {

    private final OldUsbA oldUsbA;

    public UsbCToUsbAAdapter(OldUsbA oldUsbA) {
        this.oldUsbA = oldUsbA;
    }

    @Override
    public void plugUsbC() {
        System.out.println("Адаптер: USB-C -> USB-A");
        oldUsbA.plugUsbA();
    }
}
