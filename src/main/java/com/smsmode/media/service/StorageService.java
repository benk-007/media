package com.smsmode.media.service;

import com.smsmode.media.model.MediaModel;
import java.io.InputStream;

/**
 * Service interface for file storage operations in Media service.
 */
public interface StorageService {

    /**
     * Store a file at the specified path.
     */
    String storeFile(String path, InputStream inputStream);

    /**
     * Generate the complete storage path for a media file.
     */
    String generateMediaPath(MediaModel media, String customPath);

    /**
     * Generate relative path for database storage.
     */
    String generateRelativePath(MediaModel media, String customPath);

    void deleteFile(String path);
}