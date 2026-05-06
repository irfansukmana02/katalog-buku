package com.example.katalog_buku.model;

public class BukuFiksi extends Buku {
    private final String subGenre; // Atribut spesifik untuk buku fiksi
    private final String rekomendasiUsia;

    public BukuFiksi(int id, String judul, String penulis, String[] genreTags, String imageUrl,
                     String subGenre, String rekomendasiUsia) {
        super(id, judul, penulis, genreTags, imageUrl);
        this.subGenre = subGenre;
        this.rekomendasiUsia = rekomendasiUsia;
    }

    @Override
    public String getSubGenre() {
        return subGenre;
    }

    @Override
    public String getRekomendasiUsia() {
        return rekomendasiUsia;
    }

    @Override
    public String getJenis() {
        return "Fiksi";
    }
}
