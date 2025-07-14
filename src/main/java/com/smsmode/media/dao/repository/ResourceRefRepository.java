package com.smsmode.media.dao.repository;

import com.smsmode.media.model.ResourceRefModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ResourceRefRepository extends JpaRepository<ResourceRefModel, String>, JpaSpecificationExecutor<ResourceRefModel> {
}