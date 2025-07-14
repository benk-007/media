package com.smsmode.media.resource.media;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MediaPostResource {

    @NotBlank(message = "Resource ID is required")
    private String resourceId;

    @NotBlank(message = "Service type is required")
    private String serviceType;

    // Note: fileName, contentType, fileSize seront extraits du MultipartFile
}