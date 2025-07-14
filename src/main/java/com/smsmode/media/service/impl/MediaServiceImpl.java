package com.smsmode.media.service.impl;

import com.smsmode.media.dao.service.MediaDaoService;
import com.smsmode.media.dao.service.ResourceRefDaoService;
import com.smsmode.media.dao.specification.MediaSpecification;
import com.smsmode.media.dao.specification.ResourceRefSpecification;
import com.smsmode.media.enumeration.ServiceTypeEnum;
import com.smsmode.media.exception.InternalServerException;
import com.smsmode.media.exception.ResourceNotFoundException;
import com.smsmode.media.exception.enumeration.InternalServerExceptionTitleEnum;
import com.smsmode.media.exception.enumeration.ResourceNotFoundExceptionTitleEnum;
import com.smsmode.media.mapper.MediaMapper;
import com.smsmode.media.model.MediaModel;
import com.smsmode.media.model.ResourceRefModel;
import com.smsmode.media.resource.media.MediaGetResource;
import com.smsmode.media.resource.media.MediaPatchResource;
import com.smsmode.media.service.MediaService;
import com.smsmode.media.service.StorageService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.net.URI;

/**
 * Implementation of MediaService.
 *
 * @author hamzahabchi (contact: hamza.habchi@messaging-technologies.com)
 * <p>Created 16 Jun 2025</p>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MediaServiceImpl implements MediaService {

    private final MediaDaoService mediaDaoService;
    private final ResourceRefDaoService resourceRefDaoService;
    private final MediaMapper mediaMapper;
    private final StorageService storageService;

    @Override
    @Transactional
    public ResponseEntity<MediaGetResource> uploadMedia(String serviceType, String entityId, MultipartFile file) {
        try {
            // 1. Valider le type de service
            ServiceTypeEnum serviceTypeEnum = ServiceTypeEnum.valueOf(serviceType.toUpperCase());

            // 2. Créer ou récupérer ResourceRef
            ResourceRefModel resourceRef = getOrCreateResourceRef(entityId, serviceTypeEnum);

            // 3. Créer MediaModel
            MediaModel mediaModel = new MediaModel();
            mediaModel.setFileName(file.getOriginalFilename());
            mediaModel.setContentType(file.getContentType());
            mediaModel.setFileSize(file.getSize());
            mediaModel.setResourceRef(resourceRef);

            mediaModel = mediaDaoService.save(mediaModel);

            // 4. Sauvegarder le fichier physique
            String mediaPath = storageService.generateMediaPath(mediaModel);
            String savedFileName = storageService.storeFile(mediaPath, file.getInputStream());

            if (ObjectUtils.isEmpty(savedFileName)) {
                mediaDaoService.deleteBy(MediaSpecification.withIdEqual(mediaModel.getId()));
                throw new InternalServerException(
                        InternalServerExceptionTitleEnum.FILE_UPLOAD,
                        "Failed to save media file: " + file.getOriginalFilename()
                );
            }

            return ResponseEntity.created(URI.create("")).body(mediaMapper.modelToGetResource(mediaModel));

        } catch (IOException e) {
            log.error("Error uploading media file", e);
            throw new InternalServerException(
                    InternalServerExceptionTitleEnum.FILE_UPLOAD,
                    "Failed to process media file"
            );
        } catch (IllegalArgumentException e) {
            log.error("Invalid service type: {}", serviceType);
            throw new InternalServerException(
                    InternalServerExceptionTitleEnum.FILE_PROCESSING,
                    "Invalid service type: " + serviceType
            );
        }
    }

    @Override
    public ResponseEntity<Page<MediaGetResource>> getMediaByResource(String serviceType, String entityId, String search, Pageable pageable) {
        try {
            ServiceTypeEnum serviceTypeEnum = ServiceTypeEnum.valueOf(serviceType.toUpperCase());

            Specification<MediaModel> spec = MediaSpecification.withResourceIdAndServiceType(entityId, serviceTypeEnum);

            if (search != null && !search.trim().isEmpty()) {
                spec = spec.and(MediaSpecification.withFileNameContaining(search));
            }

            Page<MediaModel> mediaModels = mediaDaoService.findAllBy(spec, pageable);
            return ResponseEntity.ok(mediaModels.map(mediaMapper::modelToGetResource));

        } catch (IllegalArgumentException e) {
            log.error("Invalid service type: {}", serviceType);
            throw new InternalServerException(
                    InternalServerExceptionTitleEnum.FILE_PROCESSING,
                    "Invalid service type: " + serviceType
            );
        }
    }

    @Override
    public ResponseEntity<Resource> downloadMedia(String mediaId) {
        MediaModel media = mediaDaoService.findOneBy(MediaSpecification.withIdEqual(mediaId));

        String mediaPath = storageService.generateMediaPath(media);
        File file = new File(mediaPath);

        if (!file.exists()) {
            throw new ResourceNotFoundException(
                    ResourceNotFoundExceptionTitleEnum.MEDIA_NOT_FOUND,
                    "Media file not found on disk: " + mediaId
            );
        }

        try {
            byte[] bytes = FileUtils.readFileToByteArray(file);
            Resource resource = new InputStreamResource(new ByteArrayInputStream(bytes));

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_TYPE, media.getContentType())
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + media.getFileName() + "\"")
                    .header(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, HttpHeaders.CONTENT_DISPOSITION)
                    .body(resource);

        } catch (IOException e) {
            log.error("Error reading media file: {}", mediaPath, e);
            throw new InternalServerException(
                    InternalServerExceptionTitleEnum.FILE_PROCESSING,
                    "Error reading media file"
            );
        }
    }

    @Override
    public ResponseEntity<MediaGetResource> getMediaById(String mediaId) {
        MediaModel media = mediaDaoService.findOneBy(MediaSpecification.withIdEqual(mediaId));
        return ResponseEntity.ok(mediaMapper.modelToGetResource(media));
    }

    @Override
    public ResponseEntity<MediaGetResource> updateMedia(String mediaId, MediaPatchResource mediaPatchResource) {
        MediaModel existingMedia = mediaDaoService.findOneBy(MediaSpecification.withIdEqual(mediaId));
        MediaModel updatedMedia = mediaMapper.patchResourceToModel(mediaPatchResource, existingMedia);
        updatedMedia = mediaDaoService.save(updatedMedia);
        return ResponseEntity.ok(mediaMapper.modelToGetResource(updatedMedia));
    }

    @Override
    @Transactional
    public ResponseEntity<Void> deleteMedia(String mediaId) {
        MediaModel media = mediaDaoService.findOneBy(MediaSpecification.withIdEqual(mediaId));

        // Supprimer le fichier physique
        String mediaPath = storageService.generateMediaPath(media);
        storageService.deleteFile(mediaPath);

        // Supprimer l'enregistrement
        mediaDaoService.deleteBy(MediaSpecification.withIdEqual(mediaId));

        return ResponseEntity.noContent().build();
    }

    @Override
    @Transactional
    public ResponseEntity<Void> deleteMediaByResource(String serviceType, String entityId) {
        try {
            ServiceTypeEnum serviceTypeEnum = ServiceTypeEnum.valueOf(serviceType.toUpperCase());

            Specification<MediaModel> spec = MediaSpecification.withResourceIdAndServiceType(entityId, serviceTypeEnum);
            Page<MediaModel> mediaModels = mediaDaoService.findAllBy(spec, Pageable.unpaged());

            for (MediaModel media : mediaModels) {
                String mediaPath = storageService.generateMediaPath(media);
                storageService.deleteFile(mediaPath);
                mediaDaoService.deleteBy(MediaSpecification.withIdEqual(media.getId()));
            }

            return ResponseEntity.noContent().build();

        } catch (IllegalArgumentException e) {
            log.error("Invalid service type: {}", serviceType);
            throw new InternalServerException(
                    InternalServerExceptionTitleEnum.FILE_PROCESSING,
                    "Invalid service type: " + serviceType
            );
        }
    }

    private ResourceRefModel getOrCreateResourceRef(String entityId, ServiceTypeEnum serviceType) {
        Specification<ResourceRefModel> spec = ResourceRefSpecification.withResourceIdAndServiceType(entityId, serviceType);

        try {
            return resourceRefDaoService.findOneBy(spec);
        } catch (ResourceNotFoundException e) {
            // Créer nouveau ResourceRef si n'existe pas
            ResourceRefModel newResourceRef = new ResourceRefModel();
            newResourceRef.setResourceId(entityId);
            newResourceRef.setServiceType(serviceType);
            return resourceRefDaoService.save(newResourceRef);
        }
    }
}