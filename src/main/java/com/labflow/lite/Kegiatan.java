package com.labflow.lite;

import java.time.LocalDate;

/**
 * Induk dari semua kegiatan (MODUL 6: abstract class).
 * Praktikum dan Tugas sama-sama punya nama, tenggat, dan status selesai,
 * jadi bagian yang sama ditulis sekali di sini.
 */
public abstract class Kegiatan {

    // MODUL 5: enkapsulasi. Field private, diakses lewat getter dan setter.
    private final String nama;
    private final LocalDate tenggat;
    private boolean selesai;

    public Kegiatan(String nama, LocalDate tenggat) {      // konstruktor
        this.nama = nama;
        this.tenggat = tenggat;
    }

    public String getNama() { return nama; }
    public LocalDate getTenggat() { return tenggat; }
    public boolean isSelesai() { return selesai; }
    public void setSelesai(boolean selesai) { this.selesai = selesai; }

    /** Method abstract: setiap turunan WAJIB menjawab sendiri jenisnya. */
    public abstract String jenis();

    /** Teks untuk daftar. Turunan boleh menimpanya (override). */
    public String ringkasan() {
        return "[" + jenis() + "] " + nama + " | tenggat " + tenggat + (selesai ? " | SELESAI" : "");
    }

    @Override
    public String toString() {
        return ringkasan();            // ListView memakai toString() untuk menampilkan isi
    }
}
