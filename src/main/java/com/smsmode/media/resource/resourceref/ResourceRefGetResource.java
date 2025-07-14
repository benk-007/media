package com.smsmode.media.resource.resourceref;

import com.smsmode.media.resource.common.AuditGetResource;
import lombok.Data;

@Data
public class ResourceRefGetResource {
    private String id;
    private String resourceId;
    private String serviceType;
    private AuditGetResource audit;
}