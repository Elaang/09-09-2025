package Sekolah.BuPasha;

// Class InstrumentsTest
public class InstrumentsTest {
    public static void main(String[] args) {
        Instruments guitar = new Instruments("Gitar", 1500000);
        Instruments piano = new Instruments("Piano", 7500000);

        guitar.displayInfo();
        System.out.println("-------------------");
        piano.displayInfo();
    }
}

