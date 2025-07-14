package com.smsmode.media.mapper;

import com.smsmode.media.model.base.AbstractBaseModel;
import com.smsmode.media.resource.common.AuditGetResource;
import com.smsmode.media.resource.image.ImageGetResource;
import com.smsmode.media.resource.image.ImagePatchResource;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-07-12T08:07:52+0100",
    comments = "version: 1.6.2, compiler: javac, environment: Java 21.0.6 (Amazon.com Inc.)"
)
@Component
public class ImageMapperImpl extends ImageMapper {

    @Override
    public ImageGetResource modelToImageGetResource(DocumentModel image) {
        if ( image == null ) {
            return null;
        }

        ImageGetResource imageGetResource = new ImageGetResource();

        imageGetResource.setId( image.getId() );
        imageGetResource.setFileName( image.getFileName() );

        afterModelToImageGetResource( image, imageGetResource );

        return imageGetResource;
    }

    @Override
    public DocumentModel patchResourceToModel(ImagePatchResource imagePatchResource, DocumentModel imageModel) {
        if ( imagePatchResource == null ) {
            return imageModel;
        }

        return imageModel;
    }

    @Override
    public AuditGetResource modelToAuditResource(AbstractBaseModel baseModel) {
        if ( baseModel == null ) {
            return null;
        }

        AuditGetResource auditGetResource = new AuditGetResource();

        auditGetResource.setCreatedBy( baseModel.getCreatedBy() );
        auditGetResource.setCreatedAt( baseModel.getCreatedAt() );
        auditGetResource.setModifiedBy( baseModel.getModifiedBy() );
        auditGetResource.setModifiedAt( baseModel.getModifiedAt() );

        return auditGetResource;
    }
}
