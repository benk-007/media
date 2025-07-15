package com.smsmode.media.service.impl;

import com.smsmode.media.dao.service.MediaDaoService;
import com.smsmode.media.dao.specification.MediaSpecification;
import com.smsmode.media.exception.InternalServerException;
import com.smsmode.media.exception.enumeration.InternalServerExceptionTitleEnum;
import com.smsmode.media.mapper.MediaMapper;
import com.smsmode.media.model.MediaModel;
import com.smsmode.media.resource.media.MediaGetResource;
import com.smsmode.media.service.MediaService;
import com.smsmode.media.service.StorageService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of MediaService.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MediaServiceImpl implements MediaService {

    private final MediaDaoService mediaDaoService;
    private final MediaMapper mediaMapper;
    private final StorageService storageService;

    @Override
    @Transactional
    public ResponseEntity<List<MediaGetResource>> uploadMedia(String filePath, MultipartFile[] files) {

        if (files == null || files.length == 0) {
            throw new InternalServerException(
                    InternalServerExceptionTitleEnum.FILE_PROCESSING,
                    "No files provided for upload"
            );
        }

        List<MediaGetResource> uploadedMedia = new ArrayList<>();

        for (MultipartFile file : files) {
            if (file != null && !file.isEmpty()) {
                try {
                    // 1. Créer MediaModel avec métadonnées extraites du fichier
                    MediaModel mediaModel = createMediaModelFromFile(file);

                    // 2. Sauvegarder en base pour obtenir l'ID
                    mediaModel = mediaDaoService.save(mediaModel);

                    // 2. Générer le chemin relatif pour stockage en BD
                    String relativePath = storageService.generateRelativePath(mediaModel, filePath);

                    // 3. Mettre à jour le filePath dans le modèle
                    mediaModel.setFilePath(relativePath);  // ← Stocker le relativePath
                    mediaModel = mediaDaoService.save(mediaModel);

                    // 4. Générer le chemin de stockage complet
                    String fullStoragePath = storageService.generateMediaPath(mediaModel, filePath);

                    // 5. Sauvegarder le fichier physique
                    String savedFileName = storageService.storeFile(fullStoragePath, file.getInputStream());

                    if (ObjectUtils.isEmpty(savedFileName)) {
                        // Rollback: supprimer l'enregistrement en cas d'échec
                        mediaDaoService.deleteBy(MediaSpecification.withIdEqual(mediaModel.getId()));
                        throw new InternalServerException(
                                InternalServerExceptionTitleEnum.FILE_UPLOAD,
                                "Failed to save media file: " + file.getOriginalFilename()
                        );
                    }

                    // 6. Ajouter à la liste des médias créés
                    uploadedMedia.add(mediaMapper.modelToGetResource(mediaModel));

                } catch (IOException e) {
                    log.error("Error processing file: {}", file.getOriginalFilename(), e);
                    throw new InternalServerException(
                            InternalServerExceptionTitleEnum.FILE_UPLOAD,
                            "Failed to process file: " + file.getOriginalFilename()
                    );
                }
            }
        }

        return ResponseEntity.created(URI.create("")).body(uploadedMedia);
    }

    @Override
    public ResponseEntity<MediaGetResource> getMediaById(String mediaId) {
        MediaModel media = mediaDaoService.findOneBy(MediaSpecification.withIdEqual(mediaId));
        return ResponseEntity.ok(mediaMapper.modelToGetResource(media));
    }

    @Override
    public ResponseEntity<Page<MediaGetResource>> getAllMedia(String search, Pageable pageable) {
        Specification<MediaModel> spec = Specification.where(null);

        if (search != null && !search.trim().isEmpty()) {
            spec = MediaSpecification.withFileNameContaining(search);
        }

        Page<MediaModel> mediaModels = mediaDaoService.findAllBy(spec, pageable);
        return ResponseEntity.ok(mediaModels.map(mediaMapper::modelToGetResource));
    }

    /**
     * Crée un MediaModel à partir des métadonnées du fichier.
     */
    private MediaModel createMediaModelFromFile(MultipartFile file) {
        MediaModel mediaModel = new MediaModel();

        // Extraire les métadonnées du fichier
        String originalFileName = file.getOriginalFilename();
        mediaModel.setFileName(originalFileName);
        mediaModel.setSize(file.getSize());
        mediaModel.setType(file.getContentType());

        // Extraire l'extension
        String extension = "";
        if (originalFileName != null && originalFileName.contains(".")) {
            extension = originalFileName.substring(originalFileName.lastIndexOf("."));
        }
        mediaModel.setExtension(extension);

        // Définir un filePath temporaire pour éviter la contrainte NOT NULL
        mediaModel.setFilePath("temp");

        return mediaModel;
    }
}