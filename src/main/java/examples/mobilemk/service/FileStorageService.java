package examples.mobilemk.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@Slf4j
public class FileStorageService {

    @Value("${app.upload.dir:uploads/car-images}")
    private String uploadDir;

    public List<String> saveFiles(MultipartFile[] files) {
        List<String> savedFilePaths = new ArrayList<>();
        
        if (files == null || files.length == 0) {
            return savedFilePaths;
        }

        try {
            // Create upload directory if it doesn't exist
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            for (MultipartFile file : files) {
                if (file != null && !file.isEmpty()) {
                    // Generate unique filename
                    String originalFilename = file.getOriginalFilename();
                    String extension = "";
                    if (originalFilename != null && originalFilename.contains(".")) {
                        extension = originalFilename.substring(originalFilename.lastIndexOf("."));
                    }
                    String uniqueFilename = UUID.randomUUID().toString() + extension;

                    // Save file
                    Path filePath = uploadPath.resolve(uniqueFilename);
                    Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

                    // Store relative path for database
                    String relativePath = "/" + uploadDir + "/" + uniqueFilename;
                    savedFilePaths.add(relativePath);
                    
                    log.info("File saved: {}", relativePath);
                }
            }
        } catch (IOException e) {
            log.error("Error saving files", e);
            throw new RuntimeException("Failed to save files: " + e.getMessage(), e);
        }

        return savedFilePaths;
    }

    public String saveFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return null;
        }
        List<String> saved = saveFiles(new MultipartFile[]{file});
        return saved.isEmpty() ? null : saved.get(0);
    }

    public void deleteFile(String filePath) {
        try {
            if (filePath != null && filePath.startsWith("/")) {
                // Remove leading slash for file system path
                Path path = Paths.get(filePath.substring(1));
                if (Files.exists(path)) {
                    Files.delete(path);
                    log.info("File deleted: {}", filePath);
                }
            }
        } catch (IOException e) {
            log.error("Error deleting file: {}", filePath, e);
        }
    }
}
