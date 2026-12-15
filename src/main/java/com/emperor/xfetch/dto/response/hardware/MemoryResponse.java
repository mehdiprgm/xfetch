package com.emperor.xfetch.dto.response.hardware;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MemoryResponse {
    private String iconName;
    private String titleName;

    private String totalSpace;
    private String freeSpace;

    private String swapTotalSpace;
    private String swapFreeSpace;
}
