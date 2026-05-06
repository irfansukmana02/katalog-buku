package com.example.katalog_buku.controller;

import com.example.katalog_buku.service.KatalogBukuService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class KatalogBukuController {

    private final KatalogBukuService katalogBukuService;

    public KatalogBukuController(KatalogBukuService katalogBukuService) {
        this.katalogBukuService = katalogBukuService;
    }

    @GetMapping("/")
    public String beranda(Model model) {
        model.addAttribute("bukuList", katalogBukuService.getSemuaBuku());
        model.addAttribute("genreMaster", katalogBukuService.getGenreMaster());
        model.addAttribute("penulisPopuler", katalogBukuService.getPenulisPopuler());
        model.addAttribute("rakBuku", katalogBukuService.getRakBuku());
        model.addAttribute("keteranganRak", katalogBukuService.getKeteranganRak());
        model.addAttribute("rakTerpopuler", katalogBukuService.getRakTerpopuler());
        return "home";
    }
}
