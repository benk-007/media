package com.smsmode.media.mapper;

import com.smsmode.media.model.ResourceRefModel;
import com.smsmode.media.model.base.AbstractBaseModel;
import com.smsmode.media.resource.common.AuditGetResource;
import com.smsmode.media.resource.resourceref.ResourceRefGetResource;
import lombok.extern.slf4j.Slf4j;
import org.mapstruct.*;

/**
 * Mapper for ResourceRef entity and resources.
 *
 * @author hamzahabchi (contact: hamza.habchi@messaging-technologies.com)
 * <p>Created 16 Jun 2025</p>
 */
@Slf4j
@Mapper(
        componentModel = "spring",
        collectionMappingStrategy = CollectionMappingStrategy.ADDER_PREFERRED,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public abstract class ResourceRefMapper {

    /**
     * Maps ResourceRefModel to ResourceRefGetResource for retrieval.
     */
    public abstract ResourceRefGetResource modelToGetResource(ResourceRefModel resourceRefModel);

    /**
     * Maps AbstractBaseModel to AuditGetResource for audit information.
     */
    public abstract AuditGetResource modelToAuditResource(AbstractBaseModel baseModel);

    /**
     * After mapping method to set audit information.
     */
    @AfterMapping
    public void afterModelToGetResource(ResourceRefModel resourceRefModel, @MappingTarget ResourceRefGetResource resourceRefGetResource) {
        resourceRefGetResource.setAudit(this.modelToAuditResource(resourceRefModel));
    }
}