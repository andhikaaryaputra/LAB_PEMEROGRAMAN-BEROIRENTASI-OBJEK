
package BAB_6_MAVEN;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class AppBukuTelp {

    public static void main(String[] args) {
        // Contoh ArrayList 1 dimensi (daftar nama lengkap)
        ArrayList<String> daftarNama = new ArrayList<>();

        // ArrayList multidimensi: [Nama Lengkap, Alamat, No Telp]
        ArrayList<ArrayList<String>> bukuTelepon = new ArrayList<>();

        // Data awal sesuai tabel di modul
        tambahKontak(daftarNama, bukuTelepon,
                "Septian Cahyadi", "Dramaga cantik residance II, Bogor", "+62 899-9506-210");
        tambahKontak(daftarNama, bukuTelepon,
                "Isnan Mulia", "Jl.Manunggal, Bogor", "+62 819-3208-0875");
        tambahKontak(daftarNama, bukuTelepon,
                "Edi Nurachmand", "Taman Cimanggu Permai, Bogor", "+62 856-9380-0384");

        while (true) {
            String[] menu = {"Lihat Buku Telepon", "Tambah Kontak", "Keluar"};
            int pilihan = JOptionPane.showOptionDialog(
                    null,
                    "Pilih menu Buku Telepon:",
                    "AppBukuTelp",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    menu,
                    menu[0]
            );

            if (pilihan == 0) {
                JOptionPane.showMessageDialog(null, formatTabel(bukuTelepon), "Daftar Buku Telepon", JOptionPane.INFORMATION_MESSAGE);
            } else if (pilihan == 1) {
                String nama = JOptionPane.showInputDialog(null, "Masukkan Nama Lengkap:");
                if (nama == null) continue;

                String alamat = JOptionPane.showInputDialog(null, "Masukkan Alamat:");
                if (alamat == null) continue;

                String noTelp = JOptionPane.showInputDialog(null, "Masukkan No Telp:");
                if (noTelp == null) continue;

                if (nama.trim().isEmpty() || alamat.trim().isEmpty() || noTelp.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Semua field wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    continue;
                }

                tambahKontak(daftarNama, bukuTelepon, nama.trim(), alamat.trim(), noTelp.trim());
                JOptionPane.showMessageDialog(null, "Kontak berhasil ditambahkan!");
            } else {
                break;
            }
        }
    }

    private static void tambahKontak(
            ArrayList<String> daftarNama,
            ArrayList<ArrayList<String>> bukuTelepon,
            String nama,
            String alamat,
            String noTelp
    ) {
        daftarNama.add(nama);

        ArrayList<String> baris = new ArrayList<>();
        baris.add(nama);
        baris.add(alamat);
        baris.add(noTelp);
        bukuTelepon.add(baris);
    }

    private static String formatTabel(ArrayList<ArrayList<String>> bukuTelepon) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-20s | %-34s | %-18s%n", "Nama Lengkap", "Alamat", "No Telp"));
        sb.append("------------------------------------------------------------------------------\n");
        for (ArrayList<String> baris : bukuTelepon) {
            sb.append(String.format("%-20s | %-34s | %-18s%n",
                    baris.get(0), baris.get(1), baris.get(2)));
        }
        return sb.toString();
    }
}
