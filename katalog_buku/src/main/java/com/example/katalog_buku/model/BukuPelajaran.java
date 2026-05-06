package com.example.katalog_buku.model;

public class BukuPelajaran extends Buku {
    private final String mataPelajaran; // Atribut spesifik untuk buku pelajaran
    private final int tingkatKelas;

    public BukuPelajaran(int id, String judul, String penulis, String[] genreTags, String imageUrl,
                         String mataPelajaran, int tingkatKelas) {
        super(id, judul, penulis, genreTags, imageUrl);
        this.mataPelajaran = mataPelajaran;
        this.tingkatKelas = tingkatKelas;
    }

    @Override
    public String getMataPelajaran() {
        return mataPelajaran;
    }

    @Override
    public int getTingkatKelas() {
        return tingkatKelas;
    }

    @Override
    public String getJenis() {
        return "Pelajaran";
    }
}
