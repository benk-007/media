package com.smsmode.media.dao.service.impl;

import com.smsmode.media.dao.repository.ResourceRefRepository;
import com.smsmode.media.dao.service.ResourceRefDaoService;
import com.smsmode.media.exception.ResourceNotFoundException;
import com.smsmode.media.exception.enumeration.ResourceNotFoundExceptionTitleEnum;
import com.smsmode.media.model.ResourceRefModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ResourceRefDaoServiceImpl implements ResourceRefDaoService {

    private final ResourceRefRepository resourceRefRepository;

    @Override
    public ResourceRefModel save(ResourceRefModel resourceRef) {
        return resourceRefRepository.save(resourceRef);
    }

    @Override
    public ResourceRefModel findOneBy(Specification<ResourceRefModel> specification) {
        return resourceRefRepository.findOne(specification).orElseThrow(
                () -> {
                    log.debug("Couldn't find any resource reference with the specified criteria");
                    return new ResourceNotFoundException(
                            ResourceNotFoundExceptionTitleEnum.RESOURCE_REF_NOT_FOUND,
                            "No resource reference found with the specified criteria");
                });
    }

    @Override
    public boolean existsBy(Specification<ResourceRefModel> specification) {
        return resourceRefRepository.exists(specification);
    }
}