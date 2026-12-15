package com.emperor.xfetch.services;

import com.emperor.nekron.libs.system.hardware.*;
import com.emperor.nekron.libs.system.software.OS;
import com.emperor.xfetch.converter.DataConverter;
import com.emperor.xfetch.dto.response.hardware.*;
import com.emperor.xfetch.dto.response.software.SystemInformationResponse;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class SystemService {

    public SystemInformationResponse getSystemInformation() throws IOException {
        var info = new SystemInformationResponse(
                "ic_pc",
                "System information",
                OS.getName(),
                OS.getArchitecture(),
                OS.getKernelModel(),
                OS.getHostName(),
                OS.getUsername(),
                OS.getHomeDirectory().replace("/", " / "),
                OS.getLanguage(),
                OS.getShell(false).replace("/", " / "),
                null
        );

        var uptime = OS.getSystemUptime();
        info.setUptime("%s hour, %s minutes, %s seconds".formatted(
                uptime.hour(), uptime.minute(), uptime.second())
        );

        return info;
    }

    public CpuResponse getCpuInformation() {
        return new CpuResponse(
                "ic_cpu",
                "CPU",
                CPU.getName(),
                CPU.getVendor(),
                CPU.getModel(),
                CPU.getStepping(),
                CPU.getProcessorID(),
                CPU.getMicroarchitecture(),
                String.valueOf(CPU.getNumberOfPhysicalCores()),
                String.valueOf(CPU.getNumberOfLogicalCores())
        );
    }

    public GpuResponse getGpuInformation() {
        var gpu = GPU.getGraphicsCards().getFirst();

        return new GpuResponse(
                "ic_gpu",
                "GPU",
                gpu.getName(),
                gpu.getVendor(),
                gpu.getDeviceId(),
                gpu.getVersionInfo(),
                DataConverter.makeBytesReadable(gpu.getVRam())
        );
    }

    public NetworkResponse getNetworkInformation() {
        var nic = NetworkCard.getNetworkInterfaces().getLast();

        return new NetworkResponse(
                "ic_wifi",
                "Network Interfaces",
                nic.getName(),
                nic.getDisplayName(),
                String.valueOf(nic.getBytesRecv()),
                String.valueOf(nic.getBytesSent()),
                String.valueOf(nic.getCollisions()),
                nic.getMacaddr(),
                String.valueOf(nic.getMTU()),
                String.valueOf(nic.getSpeed()),
                nic.isConnectorPresent() ? "Yes" : "No"
        );
    }

    public MemoryResponse getMemoryInformation() {
        var memTotalSpace = Memory.getTotalSpace();
        var memUsedSpace = Memory.getUsedSpace();

        var swapTotalSpace = Memory.getSwapTotalSpace();
        var swapUsedSpace = Memory.getSwapUsedSpace();

        return new MemoryResponse(
                "ic_memory",
                "Memory",
                "(%s / %s) %d%%".formatted(
                        DataConverter.makeBytesReadable(memUsedSpace),
                        DataConverter.makeBytesReadable(memTotalSpace),
                        (int) ((memUsedSpace * 100) / memTotalSpace)),
               DataConverter.makeBytesReadable(Memory.getFreeSpace()),
                "(%s / %s) %d%%".formatted(
                        DataConverter.makeBytesReadable(swapUsedSpace),
                        DataConverter.makeBytesReadable(swapTotalSpace),
                        (int) ((swapUsedSpace * 100) / swapTotalSpace)),
                DataConverter.makeBytesReadable(Memory.getSwapFreeSpace())
        );
    }

    public MotherboardResponse getMotherboardInformation() {
        return new MotherboardResponse(
                "ic_motherboard",
                "Motherboard",
                Motherboard.getManufacturer(),
                Motherboard.getVersion(),
                Motherboard.getSerialNumber()
        );
    }
}
