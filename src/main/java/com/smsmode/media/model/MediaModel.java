package com.smsmode.media.model;

import com.smsmode.media.model.base.AbstractBaseModel;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "X_MEDIA")
public class MediaModel extends AbstractBaseModel {

    @Column(nullable = false)
    private String fileName;

    private String contentType;

    private Long fileSize;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "RESOURCE_REF_ID", nullable = false)
    private ResourceRefModel resourceRef;
}