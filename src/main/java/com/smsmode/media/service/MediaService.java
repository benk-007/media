package com.smsmode.media.service;

import com.smsmode.media.resource.media.MediaGetResource;
import com.smsmode.media.resource.media.MediaPatchResource;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

/**
 * Service interface for Media business operations.
 *
 * @author hamzahabchi (contact: hamza.habchi@messaging-technologies.com)
 * <p>Created 16 Jun 2025</p>
 */
public interface MediaService {

    /**
     * Upload a media file for a specific service and entity.
     */
    ResponseEntity<MediaGetResource> uploadMedia(String serviceType, String entityId, MultipartFile file);  // ← Changé

    /**
     * Get all media files for a specific service and entity with pagination and search.
     */
    ResponseEntity<Page<MediaGetResource>> getMediaByResource(String serviceType, String entityId, String search, Pageable pageable);

    /**
     * Download a specific media file.
     */
    ResponseEntity<Resource> downloadMedia(String mediaId);

    /**
     * Get media information by ID.
     */
    ResponseEntity<MediaGetResource> getMediaById(String mediaId);

    /**
     * Update media metadata.
     */
    ResponseEntity<MediaGetResource> updateMedia(String mediaId, MediaPatchResource mediaPatchResource);

    /**
     * Delete a media file and its physical file.
     */
    ResponseEntity<Void> deleteMedia(String mediaId);

    /**
     * Delete all media files for a specific resource (used when a resource is deleted).
     */
    ResponseEntity<Void> deleteMediaByResource(String serviceType, String resourceId);
}