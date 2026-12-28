package BAB_6_MAVEN;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class AppLogistik {

    static class Pesanan {
        String resi;
        String penerima;
        double beratGram;
        double jarakKm;
        long totalBiaya;
        String status;

        Pesanan(String resi, String penerima, double beratGram, double jarakKm, long totalBiaya, String status) {
            this.resi = resi;
            this.penerima = penerima;
            this.beratGram = beratGram;
            this.jarakKm = jarakKm;
            this.totalBiaya = totalBiaya;
            this.status = status;
        }
    }

    private static final ArrayList<Pesanan> daftarPesanan = new ArrayList<>();
    private static int counterResi = 1001;

    public static void main(String[] args) {
        while (true) {
            String[] menu = {"Input Pesanan", "Tracking Pesanan", "Keluar"};
            int pilih = JOptionPane.showOptionDialog(
                    null,
                    "PT. XYZ - Sistem Pengiriman Antar Pulau\nPilih menu:",
                    "AppLogistik",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    menu,
                    menu[0]
            );

            if (pilih == 0) {
                inputPesanan();
            } else if (pilih == 1) {
                trackingPesanan();
            } else {
                if (konfirmasiKeluar()) {
                    break;
                }
            }
        }
    }

    private static boolean konfirmasiKeluar() {
        int res = JOptionPane.showConfirmDialog(
                null,
                "Apakah anda ingin keluar?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );
        return res == JOptionPane.YES_OPTION;
    }

    private static void inputPesanan() {
        String penerima = JOptionPane.showInputDialog(null, "Masukkan Nama Penerima:");
        if (penerima == null) {
            if (konfirmasiKeluar()) System.exit(0);
            return;
        }
        if (penerima.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nama penerima tidak boleh kosong.", "Error Info", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Double berat = inputAngka("Masukkan Berat Barang (gram, kelipatan 100 gr):");
        if (berat == null) return;

        Double jarak = inputAngka("Masukkan Jarak Tempuh (km, kelipatan 10 km):");
        if (jarak == null) return;

        if (berat <= 0 || jarak <= 0) {
            JOptionPane.showMessageDialog(null, "Masukan angka", "Error Info", JOptionPane.ERROR_MESSAGE);
            return;
        }

        long unitBerat = (long) Math.ceil(berat / 100.0);
        long unitJarak = (long) Math.ceil(jarak / 10.0);
        long biayaBerat = unitBerat * 5000L;
        long biayaJarak = unitJarak * 8000L;
        long totalBiaya = biayaBerat + biayaJarak;

        String resi = "XYZ-" + (counterResi++);
        Pesanan pesanan = new Pesanan(resi, penerima.trim(), berat, jarak, totalBiaya, "Dalam Pengiriman Antar Pulau");
        daftarPesanan.add(pesanan);

        String ringkasan = String.format(
                "Pesanan berhasil dibuat!%n" +
                "No. Resi   : %s%n" +
                "Penerima   : %s%n" +
                "Berat      : %.0f gr (%d x Rp 5.000 = Rp %,d)%n" +
                "Jarak      : %.0f km (%d x Rp 8.000 = Rp %,d)%n" +
                "Total Biaya: Rp %,d",
                resi, penerima.trim(), berat, unitBerat, biayaBerat, jarak, unitJarak, biayaJarak, totalBiaya
        );
        JOptionPane.showMessageDialog(null, ringkasan, "Informasi Pesanan", JOptionPane.INFORMATION_MESSAGE);
    }

    private static Double inputAngka(String pesan) {
        while (true) {
            String input = JOptionPane.showInputDialog(null, pesan);
            if (input == null) {
                if (konfirmasiKeluar()) {
                    System.exit(0);
                }
                return null;
            }
            try {
                return Double.parseDouble(input.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Masukan angka", "Error Info", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static void trackingPesanan() {
        if (daftarPesanan.isEmpty()) {
            JOptionPane.showMessageDialog(
                    null,
                    "Belum ada pesanan yang diinput. Silakan lakukan Input Pesanan terlebih dahulu.",
                    "Error Info",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        String resiCari = JOptionPane.showInputDialog(null, "Masukkan Nomor Resi (contoh: XYZ-1001):");
        if (resiCari == null) {
            if (konfirmasiKeluar()) System.exit(0);
            return;
        }

        for (Pesanan p : daftarPesanan) {
            if (p.resi.equalsIgnoreCase(resiCari.trim())) {
                String info = String.format(
                        "Status Resi: %s%n" +
                        "Penerima   : %s%n" +
                        "Berat      : %.0f gr%n" +
                        "Jarak      : %.0f km%n" +
                        "Total Biaya: Rp %,d%n" +
                        "Status     : %s",
                        p.resi, p.penerima, p.beratGram, p.jarakKm, p.totalBiaya, p.status
                );
                JOptionPane.showMessageDialog(null, info, "Hasil Tracking", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
        }

        JOptionPane.showMessageDialog(null, "Data tidak ditemukan", "Error Info", JOptionPane.ERROR_MESSAGE);
    }
}