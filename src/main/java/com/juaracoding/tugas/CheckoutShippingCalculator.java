package com.juaracoding.tugas;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class CheckoutShippingCalculator {

    static final double FAKTOR_VOLUMETRIK = 6000.0;
    static final long TARIF_PER_KG = 3000L;
    static final long TARIF_PER_KM = 50L;
    static final double KECEPATAN_KM_JAM = 50.0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n========================================");
        System.out.println("       CHECKOUT SHIPPING CALCULATOR");
        System.out.println("========================================");

        System.out.println("\n--- DATA PENGIRIM ---");
        System.out.print("Nama pengirim: ");
        String namaPengirim = bacaTeks(sc);
        System.out.print("Nomor HP pengirim: ");
        String hpPengirim = bacaTeks(sc);
        System.out.print("Kota asal: ");
        String kotaAsal = bacaTeks(sc);

        System.out.println("\n--- DATA PENERIMA ---");
        System.out.print("Nama penerima: ");
        String namaPenerima = bacaTeks(sc);
        System.out.print("Nomor HP penerima: ");
        String hpPenerima = bacaTeks(sc);
        System.out.print("Alamat & kota tujuan: ");
        String alamatKotaTujuan = bacaTeks(sc);

        double jarak = bacaPositifDouble(sc, "Jarak pengiriman (km): ");

        System.out.println("\n--- DATA BARANG ---");
        System.out.print("Nama barang: ");
        String namaBarang = bacaTeks(sc);
        System.out.print("Jenis barang: ");
        String jenisBarang = bacaTeks(sc);
        double beratAktual = bacaPositifDouble(sc, "Berat aktual (kg): ");
        double panjang = bacaPositifDouble(sc, "Panjang barang (cm): ");
        double lebar = bacaPositifDouble(sc, "Lebar barang (cm): ");
        double tinggi = bacaPositifDouble(sc, "Tinggi barang (cm): ");
        int koli = bacaMinimalSatuInt(sc, "Jumlah koli: ");

        double volume = hitungVolume(panjang, lebar, tinggi);
        double volumetrik = hitungVolumetrik(volume);
        int beratTagihan = hitungBeratTagihan(beratAktual, volumetrik);

        long jarakBulat = (long) Math.ceil(jarak);
        BigDecimal biayaBerat = hitungBiayaBerat(beratTagihan, TARIF_PER_KG);
        BigDecimal biayaJarak = hitungBiayaJarak(jarakBulat);
        BigDecimal totalOngkir = biayaBerat.add(biayaJarak);
        double estimasiJam = hitungEstimasiJam(jarak);

        NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        rupiah.setMaximumFractionDigits(0);

        System.out.println("\n========================================");
        System.out.println("DATA PENGIRIMAN");
        System.out.println("Nama Pengirim: " + namaPengirim);
        System.out.println("No. HP Pengirim: " + hpPengirim);
        System.out.println("Kota Asal: " + kotaAsal);
        System.out.println("Nama Penerima: " + namaPenerima);
        System.out.println("No. HP Penerima: " + hpPenerima);
        System.out.println("Alamat & Kota Tujuan: " + alamatKotaTujuan);
        System.out.printf(Locale.US, "Jarak Pengiriman: %.2f km%n", jarak);

        System.out.println("\nDATA BARANG");
        System.out.println("Nama Barang: " + namaBarang);
        System.out.println("Jenis Barang: " + jenisBarang);
        System.out.println("Jumlah Koli: " + koli);
        System.out.printf(Locale.US, "Berat Aktual: %.2f kg%n", beratAktual);
        System.out.printf(Locale.US, "Dimensi: %.1f x %.1f x %.1f cm%n", panjang, lebar, tinggi);
        System.out.printf(Locale.US, "Volume Barang: %.2f cm3%n", volume);

        System.out.println("\nHASIL PERHITUNGAN");
        System.out.printf(Locale.US, "Berat Volumetrik: %.2f kg%n", volumetrik);
        System.out.printf(Locale.US, "Berat Aktual: %.2f kg%n", beratAktual);
        System.out.println("Berat yang Ditagihkan: " + beratTagihan + " kg");
        System.out.println("Tarif per Kg: " + rupiah.format(TARIF_PER_KG));
        System.out.println("Biaya Berat: " + rupiah.format(biayaBerat));
        System.out.println("Biaya Jarak (" + rupiah.format(TARIF_PER_KM) + "/km): " + rupiah.format(biayaJarak));
        System.out.println("Total Ongkos Kirim: " + rupiah.format(totalOngkir));
        System.out.printf(Locale.US, "Estimasi Perjalanan: %.2f jam%n", estimasiJam);

        if (volumetrik > beratAktual * 3.0) {
            System.out.println("\nCatatan: Berat volumetrik jauh lebih besar dari berat aktual.");
            if (jarak >= 100.0) {
                System.out.println("Perjalanan jarak jauh (>= 100 km): pastikan packing kayu atau pelindung tambahan.");
            } else {
                System.out.println("Pastikan ukuran panjang, lebar, dan tinggi (dalam cm) sudah sesuai.");
            }
        }
        System.out.println("========================================");

        sc.close();
    }

    static double hitungVolume(double p, double l, double t) {
        return p * l * t;
    }

    static double hitungVolumetrik(double volume) {
        return volume / FAKTOR_VOLUMETRIK;
    }

    static int hitungBeratTagihan(double aktual, double volumetrik) {
        return (int) Math.ceil(Math.max(aktual, volumetrik));
    }

    static BigDecimal hitungBiayaBerat(int beratTagihan, long tarifPerKg) {
        return BigDecimal.valueOf(tarifPerKg).multiply(BigDecimal.valueOf(beratTagihan));
    }

    static BigDecimal hitungBiayaJarak(long jarakBulat) {
        return BigDecimal.valueOf(TARIF_PER_KM).multiply(BigDecimal.valueOf(jarakBulat));
    }

    static double hitungEstimasiJam(double jarak) {
        return jarak / KECEPATAN_KM_JAM;
    }

    static String bacaTeks(Scanner sc) {
        while (true) {
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) {
                return s;
            }
            System.out.print("Tidak boleh kosong, isi ulang: ");
        }
    }

    static double bacaPositifDouble(Scanner sc, String label) {
        while (true) {
            System.out.print(label);
            String s = sc.nextLine().trim().replace(',', '.');
            try {
                double n = Double.parseDouble(s);
                if (n > 0) {
                    return n;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Masukkan angka lebih dari 0.");
        }
    }

    static int bacaMinimalSatuInt(Scanner sc, String label) {
        while (true) {
            System.out.print(label);
            String s = sc.nextLine().trim();
            try {
                int n = Integer.parseInt(s);
                if (n >= 1) {
                    return n;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Masukkan bilangan bulat minimal 1.");
        }
    }
}