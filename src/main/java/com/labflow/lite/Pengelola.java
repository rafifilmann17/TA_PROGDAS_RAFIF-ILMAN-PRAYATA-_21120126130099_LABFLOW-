package com.labflow.lite;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

/**
 * Menyimpan data dan aturan program. Dipisah dari tampilan (LiteApp)
 * supaya mudah dijelaskan: LiteApp hanya memanggil method-method di sini.
 */
public class Pengelola {

    private final List<Kegiatan> daftar = new ArrayList<>();      // berisi Praktikum dan Tugas sekaligus
    private final Stack<Kegiatan> sampah = new Stack<>();         // MODUL 7: Stack, untuk urungkan hapus
    private final Queue<String> antrean = new LinkedList<>();     // MODUL 7: Queue, untuk antrean asistensi

    public List<Kegiatan> getDaftar() { return daftar; }
    public Queue<String> getAntrean() { return antrean; }

    // ---------- kegiatan ----------

    public void tambah(Kegiatan k) {
        daftar.add(k);
    }

    /** Menghapus kegiatan, tapi disimpan dulu di Stack supaya bisa dikembalikan. */
    public void hapus(Kegiatan k) {
        if (daftar.remove(k)) {
            sampah.push(k);                 // push = taruh di tumpukan paling atas
        }
    }

    /** Mengembalikan kegiatan yang TERAKHIR dihapus (LIFO). Null kalau tidak ada. */
    public Kegiatan urungkanHapus() {
        if (sampah.isEmpty()) {
            return null;
        }
        Kegiatan k = sampah.pop();          // pop = ambil dari tumpukan paling atas
        daftar.add(k);
        return k;
    }

    public int jumlahSampah() { return sampah.size(); }

    // ---------- perhitungan ----------

    /** MODUL 3 dan 2: perulangan for dengan kondisi if. */
    public int hitungSelesai() {
        int jumlah = 0;
        for (Kegiatan k : daftar) {
            if (k.isSelesai()) {
                jumlah++;
            }
        }
        return jumlah;
    }

    public int persenSelesai() {
        if (daftar.isEmpty()) {
            return 0;
        }
        return hitungSelesai() * 100 / daftar.size();
    }

    // MODUL 4: overloading. Dua method bernama sama dengan parameter berbeda.
    public String labelTenggat(Kegiatan k) {
        return labelTenggat(k.getTenggat());
    }

    public String labelTenggat(LocalDate tenggat) {
        long hari = ChronoUnit.DAYS.between(LocalDate.now(), tenggat);
        if (hari < 0) {
            return "Terlambat " + (-hari) + " hari";
        } else if (hari == 0) {
            return "Hari ini";
        } else if (hari == 1) {
            return "Besok";
        } else {
            return hari + " hari lagi";
        }
    }

    // ---------- antrean asistensi ----------

    public void masukAntrean(String nama) {
        antrean.add(nama);                  // masuk dari belakang
    }

    /** Memanggil orang PERTAMA di antrean (FIFO). Null kalau antrean kosong. */
    public String panggilBerikutnya() {
        return antrean.poll();              // poll = ambil dari depan
    }
}
