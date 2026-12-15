package com.emperor.xfetch.dto.response.hardware;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class GpuResponse {
    private String iconName;
    private String titleName;

    private String name;

    private String vendorId;
    private String deviceId;

    private String versionInfo;
    private String vram;
}
