package com.arvivore.snapchat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class MediaController {
    @Value("${file.upload-dir}")
    private String MEDIA_DIR;

    @PostMapping(value = "/upload", consumes = { "multipart/form-data" })
    public ResponseEntity<String> uploadImage(@RequestPart MultipartFile file) {
        try {
            Path mediaPath = Paths.get(MEDIA_DIR);

            // check folder exists
            if (!Files.exists(mediaPath)) {
                Files.createDirectories(mediaPath);
            }

            // save file
            Path filePath = mediaPath.resolve(file.getOriginalFilename());
            file.transferTo(filePath.toFile());

            return ResponseEntity.ok("File uploaded to " + filePath.toString());

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    "Error Saving File. Exception: " + e.getMessage());
        }
    }
}
