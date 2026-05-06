package com.example.katalog_buku.model;

public abstract class Buku {
    private final int id;
    private final String judul;
    private final String penulis;
    private final String[] genreTags; // Array 1 Dimensi: daftar genre/label untuk setiap buku
    private final String imageUrl;

    public Buku(int id, String judul, String penulis, String[] genreTags, String imageUrl) {
        this.id = id;
        this.judul = judul;
        this.penulis = penulis;
        this.genreTags = genreTags;
        this.imageUrl = imageUrl;
    }

    public int getId() {
        return id;
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public String[] getGenreTags() {
        return genreTags;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    // Getter default untuk child class-specific fields.
    // Ini membantu Thymeleaf mengakses property tanpa error pada objek Buku dasar.
    public String getSubGenre() {
        return null;
    }

    public String getRekomendasiUsia() {
        return null;
    }

    public String getMataPelajaran() {
        return null;
    }

    public int getTingkatKelas() {
        return 0;
    }

    public String getIlustrator() {
        return null;
    }

    public int getVolume() {
        return 0;
    }

    public abstract String getJenis();
}
