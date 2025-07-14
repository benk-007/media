package com.smsmode.media.service.impl;

import com.smsmode.media.model.MediaModel;
import com.smsmode.media.service.StorageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

/**
 * Implementation of StorageService for Media service file operations.
 *
 * @author hamzahabchi (contact: hamza.habchi@messaging-technologies.com)
 * <p>Created 28 Apr 2025</p>
 */
@Slf4j
@Service
public class StorageServiceImpl implements StorageService {

    @Value("${file.upload.media}")
    private String mediaUploadPath;

    @Override
    public String storeFile(String path, InputStream inputStream) {
        Path originalFilePath = Paths.get(path);
        try {
            if (!Files.exists(originalFilePath)) {
                Files.createDirectories(originalFilePath.getParent());
            }
            Files.copy(inputStream, originalFilePath, StandardCopyOption.REPLACE_EXISTING);
            return originalFilePath.getFileName().toString();
        } catch (IOException e) {
            log.error("Failed to store file at path: {}", path, e);
            return null;
        }
    }

    @Override
    public void deleteFile(String path) {
        File file = new File(path);

        if (file.exists()) {
            boolean deleted = file.delete();
            if (deleted) {
                log.info("File: '{}' deleted successfully.", path);
            } else {
                log.warn("File: '{}' deletion failed.", path);
            }
        } else {
            log.warn("File: '{}' does not exist.", path);
        }
    }

    @Override
    public String generateMediaPath(MediaModel media) {
        String extension = media.getFileName().substring(media.getFileName().lastIndexOf("."));
        return this.mediaUploadPath
                .replace(":serviceType", media.getResourceRef().getServiceType().toString().toLowerCase())
                .replace(":resourceId", media.getResourceRef().getResourceId())
                .concat("/").concat(media.getId()).concat(extension);
    }
}