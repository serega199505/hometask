package ru.aston.hometask.task3.adapter;

public class AdapterMain {
    public static void main(String[] args) {
        OldUsbA oldFlashDrive = new OldUsbA();
        UsbC modernLaptop = new UsbCToUsbAAdapter(oldFlashDrive);
        modernLaptop.plugUsbC();
    }
}
