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
 * REST Controller for Media operations.
 *
 * @author hamzahabchi (contact: hamza.habchi@messaging-technologies.com)
 * <p>Created 16 Jun 2025</p>
 */
@RequestMapping("/media")
public interface MediaController {

    /**
     * Upload a file for a specific service and entity.
     */
    @PostMapping("/{serviceType}/{entityId}")
    ResponseEntity<MediaGetResource> uploadMedia(
            @PathVariable("serviceType") String serviceType,
            @PathVariable("entityId") String entityId,
            @RequestParam("file") MultipartFile file);

    /**
     * Get all media files for a specific service and entity.
     */
    @GetMapping("/{serviceType}/{entityId}")
    ResponseEntity<Page<MediaGetResource>> getMediaByResource(
            @PathVariable("serviceType") String serviceType,
            @PathVariable("entityId") String entityId,
            @RequestParam(value = "search", required = false) String search,
            Pageable pageable);

    @GetMapping("/download/{mediaId}")
    ResponseEntity<Resource> downloadMedia(@PathVariable("mediaId") String mediaId);

    @GetMapping("/{mediaId}")
    ResponseEntity<MediaGetResource> getMediaById(@PathVariable("mediaId") String mediaId);

    @PatchMapping("/{mediaId}")
    ResponseEntity<MediaGetResource> updateMedia(
            @PathVariable("mediaId") String mediaId,
            @RequestBody @Valid MediaPatchResource mediaPatchResource);

    @DeleteMapping("/{mediaId}")
    ResponseEntity<Void> deleteMedia(@PathVariable("mediaId") String mediaId);

    /* ========== UNIT ==========


    @GetMapping("/unit/images")
    ResponseEntity<Page<MediaGetResource>> getImagesByUnitId(
            @RequestParam("unitId") String unitId,
            Pageable pageable);


    @PostMapping("/unit/images")
    ResponseEntity<MediaGetResource> uploadImageForUnit(
            @RequestParam("unitId") String unitId,
            @RequestParam("file") MultipartFile file);


    @GetMapping("/unit/images/{imageId}")
    ResponseEntity<Resource> downloadImageById(@PathVariable String imageId);


    @PatchMapping("/unit/images/{imageId}")
    ResponseEntity<MediaGetResource> updateImageById(
            @PathVariable String imageId,
            @RequestBody @Valid MediaPatchResource mediaPatchResource);


    @DeleteMapping("/unit/images/{imageId}")
    ResponseEntity<Void> deleteImageById(@PathVariable String imageId);
    */
}