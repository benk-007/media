package com.smsmode.media.dao.service;

import com.smsmode.media.model.ResourceRefModel;
import org.springframework.data.jpa.domain.Specification;

public interface ResourceRefDaoService {

    ResourceRefModel save(ResourceRefModel resourceRef);

    ResourceRefModel findOneBy(Specification<ResourceRefModel> specification);

    boolean existsBy(Specification<ResourceRefModel> specification);
}