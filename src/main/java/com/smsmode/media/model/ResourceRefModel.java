package com.smsmode.media.model;

import com.smsmode.media.enumeration.ServiceTypeEnum;
import com.smsmode.media.model.base.AbstractBaseModel;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "X_RESOURCE_REF")
public class ResourceRefModel extends AbstractBaseModel {

    @Column(nullable = false)
    private String resourceId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ServiceTypeEnum serviceType;
}