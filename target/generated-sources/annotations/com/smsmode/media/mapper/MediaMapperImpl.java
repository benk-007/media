package com.smsmode.media.mapper;

import com.smsmode.media.model.MediaModel;
import com.smsmode.media.model.base.AbstractBaseModel;
import com.smsmode.media.resource.common.AuditGetResource;
import com.smsmode.media.resource.media.MediaGetResource;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-07-16T21:29:03+0100",
    comments = "version: 1.6.2, compiler: javac, environment: Java 21.0.4 (Azul Systems, Inc.)"
)
@Component
public class MediaMapperImpl extends MediaMapper {

    @Override
    public MediaGetResource modelToGetResource(MediaModel mediaModel) {
        if ( mediaModel == null ) {
            return null;
        }

        MediaGetResource mediaGetResource = new MediaGetResource();

        mediaGetResource.setId( mediaModel.getId() );
        mediaGetResource.setFileName( mediaModel.getFileName() );
        mediaGetResource.setSize( mediaModel.getSize() );
        mediaGetResource.setType( mediaModel.getType() );
        mediaGetResource.setExtension( mediaModel.getExtension() );
        mediaGetResource.setFilePath( mediaModel.getFilePath() );

        afterModelToGetResource( mediaModel, mediaGetResource );

        return mediaGetResource;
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
