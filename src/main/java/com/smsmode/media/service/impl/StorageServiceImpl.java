package com.smsmode.media.service.impl;

import com.smsmode.media.model.MediaModel;
import com.smsmode.media.service.StorageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

/**
 * Implementation of StorageService for Media service file operations.
 */
@Slf4j
@Service
public class StorageServiceImpl implements StorageService {

    @Value("${file.upload.media}")
    private String mediaUploadBasePath;

    @Override
    public String storeFile(String path, InputStream inputStream) {
        Path filePath = Paths.get(path);
        try {
            // Créer les répertoires parents si ils n'existent pas
            if (!Files.exists(filePath.getParent())) {
                Files.createDirectories(filePath.getParent());
                log.debug("Created directories: {}", filePath.getParent());
            }

            // Copier le fichier
            Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
            log.info("File stored successfully at: {}", path);
            return filePath.getFileName().toString();

        } catch (IOException e) {
            log.error("Failed to store file at path: {}", path, e);
            return null;
        }
    }

    @Override
    public String generateMediaPath(MediaModel media, String customPath) {
        // Base path depuis configuration
        String basePath = mediaUploadBasePath;

        // Construction du chemin selon la logique
        StringBuilder pathBuilder = new StringBuilder();

        if (StringUtils.hasText(customPath)) {
            // Cas 1: Avec customPath (appelé par un autre service)
            // Exemple: basePath="/media" + customPath="units/1/images" + "/" + uuid + extension
            // Résultat: /media/units/1/images/uuid.jpg
            pathBuilder.append(basePath)
                    .append("/")
                    .append(customPath.trim())
                    .append("/")
                    .append(media.getId())
                    .append(media.getExtension());
        } else {
            // Cas 2: Sans customPath (appel direct)
            // Exemple: basePath="/media" + "/" + uuid + extension
            // Résultat: /media/uuid.jpg
            pathBuilder.append(basePath)
                    .append("/")
                    .append(media.getId())
                    .append(media.getExtension());
        }

        String fullPath = pathBuilder.toString();
        log.debug("Generated media path: {}", fullPath);

        return fullPath;
    }

    // Générer le relativePath pour stockage en BD
    @Override
    public String generateRelativePath(MediaModel media, String customPath) {
        String relativePath;

        if (StringUtils.hasText(customPath)) {
            relativePath = customPath.trim() + "/" + media.getId() + media.getExtension();
        } else {
            relativePath = media.getId() + media.getExtension();
        }

        log.debug("Generated relative path: {}", relativePath);
        return relativePath;
    }

    @Override
    public void deleteFile(String path) {
        File file = new File(path);

        if (file.exists()) {
            boolean deleted = file.delete();
            if (deleted) {
                log.info("File: '{}' delete successfully.", path);
            } else {
                log.warn("File: '{}' deletion failed.", path);
            }
        } else {
            log.warn("File: '{}' does not exists.", path);
        }
    }

}