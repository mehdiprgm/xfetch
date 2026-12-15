package com.emperor.xfetch.dto.response.hardware;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CpuResponse {
    private String iconName;
    private String titleName;

    private String name;
    private String vendor;
    private String model;

    private String stepping;
    private String processorId;
    private String microArchitecture;

    private String physicalCores;
    private String logicalCores;
}
