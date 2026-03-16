package org.kristaps.shopserver.services;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.kristaps.shopserver.repositories.bmwRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class ImageService {

    private final bmwRepository bmwRepository;

    String uploadDir = "C:\\Users\\Steps\\Desktop\\veikals\\shopserver\\Shop-Server\\bildes";

    public String writeImageToFile(MultipartFile file, Long id) {
        Path filePath = Path.of(uploadDir);
        String fileName = file.getOriginalFilename();
        Path fullPath = filePath.resolve(fileName);
        try {
            Files.copy(file.getInputStream(), fullPath, StandardCopyOption.REPLACE_EXISTING);

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
            return "error";
        }

        bmwRepository.findById(id).ifPresent(bmw -> {
            bmw.setAttelaUrl(fileName);
            bmwRepository.save(bmw);
        });

        return fileName;

    }
}
