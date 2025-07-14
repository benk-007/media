package com.smsmode.media.controller.impl;

import com.smsmode.media.controller.MediaController;
import com.smsmode.media.resource.media.MediaGetResource;
import com.smsmode.media.resource.media.MediaPatchResource;
import com.smsmode.media.service.MediaService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 * Implementation of MediaController.
 *
 * @author hamzahabchi (contact: hamza.habchi@messaging-technologies.com)
 * <p>Created 16 Jun 2025</p>
 */
@RestController
@RequiredArgsConstructor
public class MediaControllerImpl implements MediaController {

    private final MediaService mediaService;

    @Override
    public ResponseEntity<MediaGetResource> uploadMedia(String serviceType, String entityId, MultipartFile file) {
        return mediaService.uploadMedia(serviceType, entityId, file);  // ← Changé resourceId à entityId
    }

    @Override
    public ResponseEntity<Page<MediaGetResource>> getMediaByResource(String serviceType, String entityId, String search, Pageable pageable) {
        return mediaService.getMediaByResource(serviceType, entityId, search, pageable);  // ← Changé resourceId à entityId
    }

    // Les autres méthodes restent inchangées
    @Override
    public ResponseEntity<Resource> downloadMedia(String mediaId) {
        return mediaService.downloadMedia(mediaId);
    }

    @Override
    public ResponseEntity<MediaGetResource> getMediaById(String mediaId) {
        return mediaService.getMediaById(mediaId);
    }

    @Override
    public ResponseEntity<MediaGetResource> updateMedia(String mediaId, MediaPatchResource mediaPatchResource) {
        return mediaService.updateMedia(mediaId, mediaPatchResource);
    }

    @Override
    public ResponseEntity<Void> deleteMedia(String mediaId) {
        return mediaService.deleteMedia(mediaId);
    }

    /* ========== UNIT ==========

    @Override
    public ResponseEntity<Page<MediaGetResource>> getImagesByUnitId(String unitId, Pageable pageable) {
        // Redirection vers l'endpoint principal avec serviceType=UNIT
        return mediaService.getMediaByResource("UNIT", unitId, null, pageable);
    }

    @Override
    public ResponseEntity<MediaGetResource> uploadImageForUnit(String unitId, MultipartFile file) {
        // Redirection vers l'endpoint principal avec serviceType=UNIT
        return mediaService.uploadMedia("UNIT", unitId, file);
    }

    @Override
    public ResponseEntity<Resource> downloadImageById(String imageId) {
        // Redirection vers l'endpoint principal de téléchargement
        return mediaService.downloadMedia(imageId);
    }

    @Override
    public ResponseEntity<MediaGetResource> updateImageById(String imageId, MediaPatchResource mediaPatchResource) {
        // Redirection vers l'endpoint principal de mise à jour
        return mediaService.updateMedia(imageId, mediaPatchResource);
    }

    @Override
    public ResponseEntity<Void> deleteImageById(String imageId) {
        // Redirection vers l'endpoint principal de suppression
        return mediaService.deleteMedia(imageId);
    }*/
}