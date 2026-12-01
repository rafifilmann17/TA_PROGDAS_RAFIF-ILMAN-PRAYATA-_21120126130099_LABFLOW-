package com.labflow.lite;

import java.time.LocalDate;

/** Tugas (mis. tugas pendahuluan atau laporan) juga sebuah Kegiatan. */
public class Tugas extends Kegiatan {

    public Tugas(String nama, LocalDate tenggat) {
        super(nama, tenggat);
    }

    @Override
    public String jenis() { return "Tugas"; }
}
