package com.example.katalog_buku.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.katalog_buku.model.Buku;
import com.example.katalog_buku.model.BukuFiksi;
import com.example.katalog_buku.model.BukuKomik;
import com.example.katalog_buku.model.BukuPelajaran;

@Service
public class KatalogBukuService {

    private final String[] genreMaster = {
            "Fantasi", "Sejarah", "Komik", "Sains", "Pemrograman", "Petualangan"
    }; // Array 1 Dimensi: daftar genre global

    private final String[] penulisPopuler = {
            "Ayu Prasetyo", "Indra Nugraha", "Rafi Setiawan", "Nadia Kurnia", "Adi Santoso",
            "Mira Hidayat", "Tatang Ruslan", "Laras Cempaka", "Budi Santoso", "Siti Nurhaliza", "Fajar Rahman"
    }; // Array 1 Dimensi: daftar nama penulis contoh

    private final String[][] rakBuku; // Array 2 Dimensi: tata letak rak buku baris x kolom

    public KatalogBukuService() {
        rakBuku = new String[3][4];
        rakBuku[0] = new String[]{"A1: Fantasi", "A2: Komik", "A3: Sejarah", "A4: Sains"};
        rakBuku[1] = new String[]{"B1: Pemrograman", "B2: Pelajaran", "B3: Petualangan", "B4: Komik"};
        rakBuku[2] = new String[]{"C1: Ilmu", "C2: Drama", "C3: Fiksi", "C4: Motivasi"};
    }

    public List<Buku> getSemuaBuku() {
        List<Buku> daftar = new ArrayList<>();

        daftar.add(new BukuFiksi(
                1,
                "Lebah",
                penulisPopuler[0],
                new String[]{genreMaster[0], genreMaster[5]},
                "https://images.unsplash.com/photo-1544947950-fa07a98d237f?auto=format&fit=crop&w=600&q=80",
                "Fantasi Petualangan",
                "12+"));

        daftar.add(new BukuPelajaran(
                2,
                "Matematika Pintar SMP",
                penulisPopuler[1],
                new String[]{genreMaster[4], genreMaster[3]},
                "https://images.unsplash.com/photo-1524995997946-a1c2e315a42f?auto=format&fit=crop&w=600&q=80",
                "Matematika",
                8));

        daftar.add(new BukuKomik(
                3,
                "Marvel Petualang",
                penulisPopuler[2],
                new String[]{genreMaster[2], genreMaster[5]},
                "https://images.unsplash.com/photo-1588497859490-85d1c17db96d?auto=format&fit=crop&w=600&q=80",
                "Riko Arifin",
                7));

        daftar.add(new BukuFiksi(
                4,
                "Jejak Merah Langit",
                penulisPopuler[3],
                new String[]{genreMaster[0], genreMaster[1]},
                "https://images.unsplash.com/photo-1541963463532-d68292c34b19?auto=format&fit=crop&w=600&q=80",
                "Drama Sejarah",
                "15+"));

        daftar.add(new BukuPelajaran(
                5,
                "Fisika Eksplorasi SMA",
                penulisPopuler[4],
                new String[]{genreMaster[3], genreMaster[4]},
                "https://images.unsplash.com/photo-1517487881594-2787fef5ebf7?auto=format&fit=crop&w=600&q=80",
                "Fisika",
                10));

        daftar.add(new BukuKomik(
                6,
                "Spider-Man",
                penulisPopuler[5],
                new String[]{genreMaster[2], genreMaster[0]},
                "https://images.unsplash.com/photo-1612036782180-6f0b6cd846fe?auto=format&fit=crop&w=600&q=80",
                "Nadia Saputra",
                4));

        daftar.add(new BukuFiksi(
                7,
                "Kota Ajaib di Ujung Malam",
                penulisPopuler[6],
                new String[]{genreMaster[0], genreMaster[1]},
                "https://images.unsplash.com/photo-1516979187457-637abb4f9353?auto=format&fit=crop&w=600&q=80",
                "Urban Fantasi",
                "13+"));

        daftar.add(new BukuPelajaran(
                8,
                "Bahasa Indonesia Kreatif",
                penulisPopuler[7],
                new String[]{genreMaster[1], genreMaster[5]},
                "https://images.unsplash.com/photo-1496307653780-42ee777d4833?auto=format&fit=crop&w=600&q=80",
                "Bahasa Indonesia",
                9));

        // Tambahan 3 buku untuk memperkaya katalog
        daftar.add(new BukuFiksi(
                9,
                "Mimpi Indah di Savana Emas",
                penulisPopuler[8],
                new String[]{genreMaster[5], genreMaster[0]},
                "https://images.unsplash.com/photo-1516414447565-b14be0adf13e?auto=format&fit=crop&w=600&q=80",
                "Petualangan Misteri",
                "14+"));

        daftar.add(new BukuPelajaran(
                10,
                "Kimia Dasar untuk Pemula",
                penulisPopuler[9],
                new String[]{genreMaster[3], genreMaster[4]},
                "https://images.unsplash.com/photo-1532012197267-da84d127e765?auto=format&fit=crop&w=600&q=80",
                "Kimia",
                11));

        daftar.add(new BukuKomik(
                11,
                "Spider-Man 2",
                penulisPopuler[10],
                new String[]{genreMaster[2], genreMaster[0]},
                "https://images.unsplash.com/photo-1635805737707-575885ab0820?auto=format&fit=crop&w=600&q=80",
                "Hendra Wijaya",
                12));

        return daftar;
    }

    public String[] getGenreMaster() {
        return genreMaster;
    }

    public String[] getPenulisPopuler() {
        return penulisPopuler;
    }

    public String[][] getRakBuku() {
        return rakBuku;
    }

    public String getKeteranganRak() {
        return "Rak buku di perpustakaan dibagi menjadi 3 baris dan 4 kolom untuk memudahkan pencarian kategori.";
    }

    public String getRakTerpopuler() {
        return rakBuku[1][0];
    }

    public List<String> getRingkasanRak() {
        List<String> ringkasan = new ArrayList<>();
        for (int baris = 0; baris < rakBuku.length; baris++) {
            ringkasan.add("Baris " + (baris + 1) + ": " + String.join(" | ", rakBuku[baris]));
        }
        return ringkasan;
    }
}
