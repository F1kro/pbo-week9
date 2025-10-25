public class EDriveOOP {
    public static void main(String[] args) {
        KendaraanListrik[] kendaraanList = {
            new MobilListrik(80, 20, 10),
            new MotorListrik(30, 10, 5),
            new MobilListrik(60, 45, 12),
            new MotorListrik(25, 20, 4)
        };

        double totalWaktu = 0;
        double totalEnergi = 0;

        for (KendaraanListrik k : kendaraanList) {
            double waktu = k.hitungWaktuPengisian();
            double energi = k.hitungEnergiDibutuhkan();

            if (k instanceof MobilListrik) {
                System.out.printf("Mobil Listrik - waktu: %.4f jam, energi: %.1f kWh%n",
                        bulatkanAngka(waktu), energi);
            } else if (k instanceof MotorListrik) {
                System.out.printf("Motor Listrik - waktu: %.4f jam, energi: %.1f kWh%n",
                        bulatkanAngka(waktu), energi);
            }

            totalWaktu += waktu;
            totalEnergi += energi;
        }

        System.out.printf("Total waktu pengisian seluruh kendaraan: %.4f jam%n", bulatkanAngka(totalWaktu));
        System.out.printf("Total energi dibutuhkan: %.1f kWh%n", totalEnergi);
    }

    // Membulatkan angka agar hasilnya rapi sesuai contoh output
    private static double bulatkanAngka(double nilai) {
        return Math.round(nilai * 10000.0) / 10000.0;
    }
}
