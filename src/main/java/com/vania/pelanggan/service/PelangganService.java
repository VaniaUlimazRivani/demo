package com.vania.pelanggan.service;

import com.vania.pelanggan.model.Pelanggan;
import com.vania.pelanggan.repository.PelangganRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PelangganService {

    private final PelangganRepository pelangganRepository;

    public PelangganService(PelangganRepository pelangganRepository) {
        this.pelangganRepository = pelangganRepository;
    }

    // Mendapatkan semua pelanggan
    public List<Pelanggan> getAllPelanggan() {
        return pelangganRepository.findAll();
    }

    // Mendapatkan pelanggan berdasarkan ID
    public Pelanggan getPelangganById(Long id) {
        Optional<Pelanggan> pelanggan = pelangganRepository.findById(id);
        return pelanggan.orElse(null);
    }

    // Membuat pelanggan baru
    public Pelanggan createPelanggan(Pelanggan pelanggan) {
        return pelangganRepository.save(pelanggan);
    }

    // Menghapus pelanggan berdasarkan ID
    public void deletePelanggan(Long id) {
        pelangganRepository.deleteById(id);
    }
}
