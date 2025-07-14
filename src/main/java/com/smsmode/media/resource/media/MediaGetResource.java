package com.smsmode.media.resource.media;

import com.smsmode.media.resource.common.AuditGetResource;
import lombok.Data;

@Data
public class MediaGetResource {
    private String id;
    private String fileName;
    private String contentType;
    private Long fileSize;
    private String resourceId;
    private String serviceType;
    private AuditGetResource audit;
}