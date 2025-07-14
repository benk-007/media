package com.smsmode.media.mapper;

import com.smsmode.media.model.base.AbstractBaseModel;
import com.smsmode.media.resource.common.AuditGetResource;
import com.smsmode.media.resource.guest.GuestIdDocumentPostResource;
import com.smsmode.media.resource.iddocument.IdDocumentPatchResource;
import com.smsmode.media.resource.iddocument.IdentityDocumentItemGetResource;
import com.smsmode.media.resource.iddocument.IdentityDocumentPostResource;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-07-12T08:07:52+0100",
    comments = "version: 1.6.2, compiler: javac, environment: Java 21.0.6 (Amazon.com Inc.)"
)
@Component
public class IdentityDocumentMapperImpl extends IdentityDocumentMapper {

    @Override
    public IdentityDocumentModel postResourceToModel(IdentityDocumentPostResource identityDocumentPostResource) {
        if ( identityDocumentPostResource == null ) {
            return null;
        }

        IdentityDocumentModel identityDocumentModel = new IdentityDocumentModel();

        identityDocumentModel.setType( identityDocumentPostResource.getType() );
        identityDocumentModel.setValue( identityDocumentPostResource.getValue() );
        identityDocumentModel.setExpirationDate( identityDocumentPostResource.getExpirationDate() );

        return identityDocumentModel;
    }

    @Override
    public IdentityDocumentModel postResourceToModel(GuestIdDocumentPostResource identityDocumentPostResource) {
        if ( identityDocumentPostResource == null ) {
            return null;
        }

        IdentityDocumentModel identityDocumentModel = new IdentityDocumentModel();

        identityDocumentModel.setType( identityDocumentPostResource.getType() );
        identityDocumentModel.setValue( identityDocumentPostResource.getValue() );
        identityDocumentModel.setExpirationDate( identityDocumentPostResource.getExpirationDate() );

        return identityDocumentModel;
    }

    @Override
    public IdentityDocumentItemGetResource modelToItemGetResource(IdentityDocumentModel identityDocumentModel) {
        if ( identityDocumentModel == null ) {
            return null;
        }

        IdentityDocumentItemGetResource identityDocumentItemGetResource = new IdentityDocumentItemGetResource();

        identityDocumentItemGetResource.setId( identityDocumentModel.getId() );
        identityDocumentItemGetResource.setType( identityDocumentModel.getType() );
        identityDocumentItemGetResource.setValue( identityDocumentModel.getValue() );
        identityDocumentItemGetResource.setExpirationDate( identityDocumentModel.getExpirationDate() );

        afterModelToItemGetResource( identityDocumentModel, identityDocumentItemGetResource );

        return identityDocumentItemGetResource;
    }

    @Override
    public IdentityDocumentModel patchResourceToModel(IdDocumentPatchResource idDocumentPatchResource, IdentityDocumentModel idDocumentModel) {
        if ( idDocumentPatchResource == null ) {
            return idDocumentModel;
        }

        if ( idDocumentPatchResource.getType() != null ) {
            idDocumentModel.setType( idDocumentPatchResource.getType() );
        }
        if ( idDocumentPatchResource.getValue() != null ) {
            idDocumentModel.setValue( idDocumentPatchResource.getValue() );
        }
        if ( idDocumentPatchResource.getExpirationDate() != null ) {
            idDocumentModel.setExpirationDate( idDocumentPatchResource.getExpirationDate() );
        }

        return idDocumentModel;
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
