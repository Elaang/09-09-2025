package Sekolah.BuPasha;

public class Instruments {
    private String name;
    private double price;

    // Constructor
    public Instruments(String name, double price) {
        this.name = name;
        this.price = price;
    }
    // Method untuk menampilkan informasi
    public void displayInfo() {
        System.out.println("Instrument Name : " + name);
        System.out.println("Instrument Price: Rp" + price);
    }
}
