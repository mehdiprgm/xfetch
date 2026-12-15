package com.emperor.xfetch.controllers;

import com.emperor.xfetch.dto.response.hardware.*;
import com.emperor.xfetch.dto.response.software.SystemInformationResponse;
import com.emperor.xfetch.services.SystemService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/sys")
@AllArgsConstructor
public class SystemController {
    private final SystemService service;

    @GetMapping("/info")
    public ResponseEntity<SystemInformationResponse> getSystemInformation() throws IOException {
        var response = service.getSystemInformation();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/cpu")
    public ResponseEntity<CpuResponse> getCpuInformation() {
        var response = service.getCpuInformation();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/gpu")
    public ResponseEntity<GpuResponse> getGpuInformation() {
        var response = service.getGpuInformation();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/network")
    public ResponseEntity<NetworkResponse> getNetworkInformation() {
        var response = service.getNetworkInformation();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/memory")
    public ResponseEntity<MemoryResponse> getMemoryInformation() {
        var response = service.getMemoryInformation();
        return ResponseEntity.ok(response);
    }

    @GetMapping("motherboard")
    public ResponseEntity<MotherboardResponse> getMotherboardInformation() {
        var response = service.getMotherboardInformation();
        return ResponseEntity.ok(response);
    }
}