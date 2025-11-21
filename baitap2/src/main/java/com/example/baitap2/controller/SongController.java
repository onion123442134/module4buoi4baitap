package com.example.baitap2.controller;

import com.example.baitap2.model.Song;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
public class SongController {

    private List<Song> songs = new ArrayList<>();
    private final String UPLOAD_DIR = "uploads/";

    private final String[] allowedExtensions = {".mp3", ".wav", ".ogg", ".m4p"};

    @GetMapping("/")
    public String showUploadForm(Model model) {
        model.addAttribute("song", new Song());
        model.addAttribute("genres", new String[]{"Pop", "Rock", "Jazz", "Classical", "Hip-hop"});
        return "upload";
    }

    @PostMapping("/upload")
    public String uploadSong(@ModelAttribute Song song,
                             @RequestParam("file") MultipartFile file,
                             Model model) throws IOException {

        if (file.isEmpty()) {
            model.addAttribute("error", "Bạn chưa chọn file.");
            return "upload";
        }

        // Kiểm tra extension
        boolean valid = false;
        String originalFilename = file.getOriginalFilename();
        for (String ext : allowedExtensions) {
            if (originalFilename != null && originalFilename.toLowerCase().endsWith(ext)) {
                valid = true;
                break;
            }
        }
        if (!valid) {
            model.addAttribute("error", "File không hợp lệ! Chỉ chấp nhận: .mp3, .wav, .ogg, .m4p");
            return "upload";
        }

        File uploadDir = new File("D:/CodeGym/Module4/buoi4/baitap//baitap2/song/");
        if (!uploadDir.exists()) uploadDir.mkdirs();

        String filePath = uploadDir.getAbsolutePath() + File.separator + originalFilename;
        file.transferTo(new File(filePath));

        song.setFilePath(filePath);
        songs.add(song);

        return "redirect:/songs";
    }


    @GetMapping("/songs")
    public String listSongs(Model model) {
        model.addAttribute("songs", songs);
        return "list";
    }

}
