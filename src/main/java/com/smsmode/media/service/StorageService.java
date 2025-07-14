package com.smsmode.media.service;

import com.smsmode.media.model.MediaModel;
import java.io.InputStream;

/**
 * Service interface for file storage operations in Media service.
 *
 * @author hamzahabchi (contact: hamza.habchi@messaging-technologies.com)
 * <p>Created 28 Apr 2025</p>
 */
public interface StorageService {

    String storeFile(String path, InputStream inputStream);

    void deleteFile(String path);

    String generateMediaPath(MediaModel media);
}