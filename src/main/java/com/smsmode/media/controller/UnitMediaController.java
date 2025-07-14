package com.smsmode.media.controller;

import com.smsmode.media.resource.media.MediaGetResource;
import com.smsmode.media.resource.media.MediaPatchResource;
import jakarta.validation.Valid;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * REST Controller for Unit Media operations.
 * Replaces the ImageController from Unit service.
 *
 * @author hamzahabchi (contact: hamza.habchi@messaging-technologies.com)
 * <p>Created 14 Jul 2025</p>
 */
@RequestMapping("/unit")
public interface UnitMediaController {

    /**
     * Get all images/media for a specific unit.
     */
    @GetMapping
    ResponseEntity<Page<MediaGetResource>> getUnitMedia(
            @RequestParam("unitId") String unitId,
            Pageable pageable);

    /**
     * Upload image/media for a specific unit.
     */
    @PostMapping
    ResponseEntity<MediaGetResource> uploadUnitMedia(
            @RequestParam("unitId") String unitId,
            @RequestParam("file") MultipartFile file);

    /**
     * Download/get a specific media file by ID.
     */
    @GetMapping("/{mediaId}")
    ResponseEntity<Resource> downloadUnitMedia(@PathVariable("mediaId") String mediaId);

    /**
     * Update media metadata by ID.
     */
    @PatchMapping("/{mediaId}")
    ResponseEntity<MediaGetResource> updateUnitMedia(
            @PathVariable("mediaId") String mediaId,
            @RequestBody @Valid MediaPatchResource mediaPatchResource);

    /**
     * Delete media by ID.
     */
    @DeleteMapping("/{mediaId}")
    ResponseEntity<Void> deleteUnitMedia(@PathVariable("mediaId") String mediaId);
}