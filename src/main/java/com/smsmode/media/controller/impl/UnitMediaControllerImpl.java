package com.smsmode.media.controller.impl;

import com.smsmode.media.controller.UnitMediaController;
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
 * Implementation of UnitMediaController.
 * Handles all media operations for Unit service.
 *
 * @author hamzahabchi (contact: hamza.habchi@messaging-technologies.com)
 * <p>Created 14 Jul 2025</p>
 */
@RestController
@RequiredArgsConstructor
public class UnitMediaControllerImpl implements UnitMediaController {

    private final MediaService mediaService;
    private static final String UNIT_SERVICE_TYPE = "UNIT";

    @Override
    public ResponseEntity<Page<MediaGetResource>> getUnitMedia(String unitId, Pageable pageable) {
        return mediaService.getMediaByResource(UNIT_SERVICE_TYPE, unitId, null, pageable);
    }

    @Override
    public ResponseEntity<MediaGetResource> uploadUnitMedia(String unitId, MultipartFile file) {
        return mediaService.uploadMedia(UNIT_SERVICE_TYPE, unitId, file);
    }

    @Override
    public ResponseEntity<Resource> downloadUnitMedia(String mediaId) {
        return mediaService.downloadMedia(mediaId);
    }

    @Override
    public ResponseEntity<MediaGetResource> updateUnitMedia(String mediaId, MediaPatchResource mediaPatchResource) {
        return mediaService.updateMedia(mediaId, mediaPatchResource);
    }

    @Override
    public ResponseEntity<Void> deleteUnitMedia(String mediaId) {
        return mediaService.deleteMedia(mediaId);
    }
}