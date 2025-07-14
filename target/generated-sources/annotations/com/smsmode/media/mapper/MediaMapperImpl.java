package com.smsmode.media.mapper;

import com.smsmode.media.enumeration.ServiceTypeEnum;
import com.smsmode.media.model.MediaModel;
import com.smsmode.media.model.ResourceRefModel;
import com.smsmode.media.model.base.AbstractBaseModel;
import com.smsmode.media.resource.common.AuditGetResource;
import com.smsmode.media.resource.media.MediaGetResource;
import com.smsmode.media.resource.media.MediaPatchResource;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-07-14T12:42:56+0100",
    comments = "version: 1.6.2, compiler: javac, environment: Java 21.0.6 (Amazon.com Inc.)"
)
@Component
public class MediaMapperImpl extends MediaMapper {

    @Override
    public MediaGetResource modelToGetResource(MediaModel mediaModel) {
        if ( mediaModel == null ) {
            return null;
        }

        MediaGetResource mediaGetResource = new MediaGetResource();

        mediaGetResource.setResourceId( mediaModelResourceRefResourceId( mediaModel ) );
        ServiceTypeEnum serviceType = mediaModelResourceRefServiceType( mediaModel );
        if ( serviceType != null ) {
            mediaGetResource.setServiceType( serviceType.name() );
        }
        mediaGetResource.setId( mediaModel.getId() );
        mediaGetResource.setFileName( mediaModel.getFileName() );
        mediaGetResource.setContentType( mediaModel.getContentType() );
        mediaGetResource.setFileSize( mediaModel.getFileSize() );

        afterModelToGetResource( mediaModel, mediaGetResource );

        return mediaGetResource;
    }

    @Override
    public MediaModel patchResourceToModel(MediaPatchResource mediaPatchResource, MediaModel mediaModel) {
        if ( mediaPatchResource == null ) {
            return mediaModel;
        }

        if ( mediaPatchResource.getFileName() != null ) {
            mediaModel.setFileName( mediaPatchResource.getFileName() );
        }

        return mediaModel;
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

    private String mediaModelResourceRefResourceId(MediaModel mediaModel) {
        ResourceRefModel resourceRef = mediaModel.getResourceRef();
        if ( resourceRef == null ) {
            return null;
        }
        return resourceRef.getResourceId();
    }

    private ServiceTypeEnum mediaModelResourceRefServiceType(MediaModel mediaModel) {
        ResourceRefModel resourceRef = mediaModel.getResourceRef();
        if ( resourceRef == null ) {
            return null;
        }
        return resourceRef.getServiceType();
    }
}
