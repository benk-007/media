package com.smsmode.media.dao.specification;

import com.smsmode.media.model.MediaModel;
import com.smsmode.media.model.MediaModel_;
import com.smsmode.media.model.ResourceRefModel;
import com.smsmode.media.model.ResourceRefModel_;
import com.smsmode.media.enumeration.ServiceTypeEnum;
import jakarta.persistence.criteria.Join;
import org.springframework.data.jpa.domain.Specification;

public class MediaSpecification {

    public static Specification<MediaModel> withIdEqual(String mediaId) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get(MediaModel_.id), mediaId);
    }

    public static Specification<MediaModel> withResourceId(String resourceId) {
        return (root, query, criteriaBuilder) -> {
            Join<MediaModel, ResourceRefModel> join = root.join(MediaModel_.resourceRef);
            return criteriaBuilder.equal(join.get(ResourceRefModel_.resourceId), resourceId);
        };
    }

    public static Specification<MediaModel> withServiceType(ServiceTypeEnum serviceType) {
        return (root, query, criteriaBuilder) -> {
            Join<MediaModel, ResourceRefModel> join = root.join(MediaModel_.resourceRef);
            return criteriaBuilder.equal(join.get(ResourceRefModel_.serviceType), serviceType);
        };
    }

    public static Specification<MediaModel> withResourceIdAndServiceType(String resourceId, ServiceTypeEnum serviceType) {
        return withResourceId(resourceId).and(withServiceType(serviceType));
    }

    public static Specification<MediaModel> withFileNameContaining(String fileName) {
        return (root, query, criteriaBuilder) -> {
            if (fileName == null || fileName.trim().isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            String likePattern = "%" + fileName.toLowerCase() + "%";
            return criteriaBuilder.like(criteriaBuilder.lower(root.get(MediaModel_.fileName)), likePattern);
        };
    }

    public static Specification<MediaModel> withContentType(String contentType) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get(MediaModel_.contentType), contentType);
    }
}