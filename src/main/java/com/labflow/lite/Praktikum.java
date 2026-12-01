package com.labflow.lite;

import java.time.LocalDate;

/** Praktikum adalah sebuah Kegiatan (MODUL 6: pewarisan dengan extends). */
public class Praktikum extends Kegiatan {

    private final String mataKuliah;

    public Praktikum(String nama, String mataKuliah, LocalDate tenggat) {
        super(nama, tenggat);               // memanggil konstruktor induk
        this.mataKuliah = mataKuliah;
    }

    public String getMataKuliah() { return mataKuliah; }

    @Override
    public String jenis() { return "Praktikum"; }

    @Override
    public String ringkasan() {             // menimpa method induk, ditambah mata kuliah
        return super.ringkasan() + " | " + mataKuliah;
    }
}
