document.addEventListener('DOMContentLoaded', function() {
    const filterButtons = document.querySelectorAll('.filter-btn');
    const cards = document.querySelectorAll('.buku-card');
    const modalOverlay = document.getElementById('bookModalOverlay');
    const modalClose = document.getElementById('modalClose');
    const modalImage = document.getElementById('modalImage');
    const modalTitle = document.getElementById('modalTitle');
    const modalAuthor = document.getElementById('modalAuthor');
    const modalType = document.getElementById('modalType');
    const modalTags = document.getElementById('modalTags');
    const modalDetails = document.getElementById('modalDetails');

    filterButtons.forEach(button => {
        button.addEventListener('click', () => {
            filterButtons.forEach(btn => btn.classList.remove('active'));
            button.classList.add('active');
            const filter = button.getAttribute('data-filter');

            cards.forEach(card => {
                const jenis = card.getAttribute('data-jenis');
                if (filter === 'all' || jenis === filter) {
                    card.style.display = 'grid';
                    card.classList.add('slide-up');
                } else {
                    card.style.display = 'none';
                }
            });
        });
    });

    const openModal = card => {
        modalImage.src = card.dataset.image;
        modalImage.alt = card.dataset.judul;
        modalTitle.textContent = card.dataset.judul;
        modalAuthor.textContent = card.dataset.penulis;
        modalType.textContent = card.dataset.jenis;

        modalTags.innerHTML = '';
        card.dataset.tags.split(',').forEach(tag => {
            const span = document.createElement('span');
            span.textContent = tag.trim();
            modalTags.appendChild(span);
        });

        modalDetails.innerHTML = '';
        const jenis = card.dataset.jenis;

        if (jenis === 'Fiksi') {
            const sub = document.createElement('p');
            sub.innerHTML = `<strong>Sub-Genre:</strong> ${card.dataset.subgenre}`;
            const usia = document.createElement('p');
            usia.innerHTML = `<strong>Rekomendasi Usia:</strong> ${card.dataset.rekomendasiUsia}`;
            modalDetails.appendChild(sub);
            modalDetails.appendChild(usia);
        } else if (jenis === 'Pelajaran') {
            const mata = document.createElement('p');
            mata.innerHTML = `<strong>Mata Pelajaran:</strong> ${card.dataset.mataPelajaran}`;
            const kelas = document.createElement('p');
            kelas.innerHTML = `<strong>Tingkat Kelas:</strong> ${card.dataset.tingkatKelas}`;
            modalDetails.appendChild(mata);
            modalDetails.appendChild(kelas);
        } else if (jenis === 'Komik') {
            const il = document.createElement('p');
            il.innerHTML = `<strong>Ilustrator:</strong> ${card.dataset.ilustrator}`;
            const vol = document.createElement('p');
            vol.innerHTML = `<strong>Volume:</strong> ${card.dataset.volume}`;
            modalDetails.appendChild(il);
            modalDetails.appendChild(vol);
        }

        modalOverlay.classList.add('active');
    };

    const closeModal = () => {
        modalOverlay.classList.remove('active');
    };

    cards.forEach(card => {
        card.addEventListener('click', () => openModal(card));
    });

    modalClose.addEventListener('click', closeModal);
    modalOverlay.addEventListener('click', event => {
        if (event.target === modalOverlay) {
            closeModal();
        }
    });

    document.addEventListener('keydown', event => {
        if (event.key === 'Escape') {
            closeModal();
        }
    });
});
