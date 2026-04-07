package org.kristaps.shopserver.controllers;

import org.kristaps.shopserver.services.ImageService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;

@CrossOrigin(origins = { "*" }, allowedHeaders = "*", methods = { RequestMethod.GET, RequestMethod.POST,
        RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS })
@RestController
@RequiredArgsConstructor
public class ImageController {

    private final ImageService imageService;
    @Value("${uploadDir}")
    private String uploadDir;

    @PostMapping("/api/v1/upload")
    public ResponseEntity<String> uploadImage(@RequestParam("file") MultipartFile file, @RequestParam("id") Long id) {
        String fileName = imageService.writeImageToFile(file, id);
        if (fileName == null) {
            return ResponseEntity.status(500).body("Error uploading file");
        }
        return ResponseEntity.ok(fileName);
    }
}
