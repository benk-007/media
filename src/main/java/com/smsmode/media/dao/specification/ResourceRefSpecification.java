package com.smsmode.media.dao.specification;

import com.smsmode.media.model.ResourceRefModel;
import com.smsmode.media.model.ResourceRefModel_;
import com.smsmode.media.enumeration.ServiceTypeEnum;
import org.springframework.data.jpa.domain.Specification;

public class ResourceRefSpecification {

    public static Specification<ResourceRefModel> withIdEqual(String resourceRefId) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get(ResourceRefModel_.id), resourceRefId);
    }

    public static Specification<ResourceRefModel> withResourceId(String resourceId) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get(ResourceRefModel_.resourceId), resourceId);
    }

    public static Specification<ResourceRefModel> withServiceType(ServiceTypeEnum serviceType) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get(ResourceRefModel_.serviceType), serviceType);
    }

    public static Specification<ResourceRefModel> withResourceIdAndServiceType(String resourceId, ServiceTypeEnum serviceType) {
        return withResourceId(resourceId).and(withServiceType(serviceType));
    }
}