package com.smsmode.media.mapper;

import com.smsmode.media.model.ResourceRefModel;
import com.smsmode.media.model.base.AbstractBaseModel;
import com.smsmode.media.resource.common.AuditGetResource;
import com.smsmode.media.resource.resourceref.ResourceRefGetResource;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-07-14T12:42:57+0100",
    comments = "version: 1.6.2, compiler: javac, environment: Java 21.0.6 (Amazon.com Inc.)"
)
@Component
public class ResourceRefMapperImpl extends ResourceRefMapper {

    @Override
    public ResourceRefGetResource modelToGetResource(ResourceRefModel resourceRefModel) {
        if ( resourceRefModel == null ) {
            return null;
        }

        ResourceRefGetResource resourceRefGetResource = new ResourceRefGetResource();

        resourceRefGetResource.setId( resourceRefModel.getId() );
        resourceRefGetResource.setResourceId( resourceRefModel.getResourceId() );
        if ( resourceRefModel.getServiceType() != null ) {
            resourceRefGetResource.setServiceType( resourceRefModel.getServiceType().name() );
        }

        afterModelToGetResource( resourceRefModel, resourceRefGetResource );

        return resourceRefGetResource;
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
