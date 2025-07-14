package com.smsmode.media.mapper;

import com.smsmode.media.model.GuestModel;
import com.smsmode.media.model.base.AbstractBaseModel;
import com.smsmode.media.resource.common.AuditGetResource;
import com.smsmode.media.resource.guest.GuestItemGetResource;
import com.smsmode.media.resource.guest.GuestPatchResource;
import com.smsmode.media.resource.guest.GuestPostResource;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-07-12T08:07:52+0100",
    comments = "version: 1.6.2, compiler: javac, environment: Java 21.0.6 (Amazon.com Inc.)"
)
@Component
public class GuestMapperImpl extends MediaMapper {

    @Override
    public GuestModel postResourceToModel(GuestPostResource guestPostResource) {
        if ( guestPostResource == null ) {
            return null;
        }

        GuestModel guestModel = new GuestModel();

        guestModel.setFirstName( guestPostResource.getFirstName() );
        guestModel.setLastName( guestPostResource.getLastName() );
        guestModel.setContact( guestPostResource.getContact() );
        guestModel.setAddress( guestPostResource.getAddress() );
        guestModel.setBirthDate( guestPostResource.getBirthDate() );

        return guestModel;
    }

    @Override
    public GuestItemGetResource modelToGetResource(GuestModel guestModel) {
        if ( guestModel == null ) {
            return null;
        }

        GuestItemGetResource guestItemGetResource = new GuestItemGetResource();

        guestItemGetResource.setId( guestModel.getId() );
        guestItemGetResource.setFirstName( guestModel.getFirstName() );
        guestItemGetResource.setLastName( guestModel.getLastName() );
        guestItemGetResource.setContact( guestModel.getContact() );
        guestItemGetResource.setAddress( guestModel.getAddress() );
        guestItemGetResource.setBirthDate( guestModel.getBirthDate() );

        afterModelToItemGetResource( guestModel, guestItemGetResource );

        return guestItemGetResource;
    }

    @Override
    public GuestModel patchResourceToModel(GuestPatchResource guestPatchResource, GuestModel guestModel) {
        if ( guestPatchResource == null ) {
            return guestModel;
        }

        if ( guestPatchResource.getFirstName() != null ) {
            guestModel.setFirstName( guestPatchResource.getFirstName() );
        }
        if ( guestPatchResource.getLastName() != null ) {
            guestModel.setLastName( guestPatchResource.getLastName() );
        }
        if ( guestPatchResource.getContact() != null ) {
            guestModel.setContact( guestPatchResource.getContact() );
        }
        if ( guestPatchResource.getAddress() != null ) {
            guestModel.setAddress( guestPatchResource.getAddress() );
        }
        if ( guestPatchResource.getBirthDate() != null ) {
            guestModel.setBirthDate( guestPatchResource.getBirthDate() );
        }

        return guestModel;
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
