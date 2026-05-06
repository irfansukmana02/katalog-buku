package com.example.katalog_buku.model;

public class BukuKomik extends Buku {
    private final String ilustrator; // Atribut spesifik untuk buku komik
    private final int volume;

    public BukuKomik(int id, String judul, String penulis, String[] genreTags, String imageUrl,
                     String ilustrator, int volume) {
        super(id, judul, penulis, genreTags, imageUrl);
        this.ilustrator = ilustrator;
        this.volume = volume;
    }

    @Override
    public String getIlustrator() {
        return ilustrator;
    }

    @Override
    public int getVolume() {
        return volume;
    }

    @Override
    public String getJenis() {
        return "Komik";
    }
}
