package com.quickboot.monitor.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.quickboot.common.core.domain.R;
import com.quickboot.monitor.vo.ServerInfoVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.GlobalMemory;
import oshi.hardware.HardwareAbstractionLayer;

import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.net.InetAddress;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/**
 * 服务器监控控制器
 */
@RestController
@RequestMapping("/monitor/server")
@Tag(name = "服务器监控")
public class ServerMonitorController {

    @GetMapping
    @Operation(summary = "获取服务器信息")
    @SaCheckPermission("monitor:server:query")
    public R<ServerInfoVO> getServerInfo() {
        ServerInfoVO serverInfo = new ServerInfoVO();

        SystemInfo si = new SystemInfo();
        HardwareAbstractionLayer hal = si.getHardware();

        // CPU信息
        setCpuInfo(serverInfo, hal.getProcessor());
        // 内存信息
        setMemInfo(serverInfo, hal.getMemory());
        // JVM信息
        setJvmInfo(serverInfo);
        // 系统信息
        setSysInfo(serverInfo);

        return R.ok(serverInfo);
    }

    private void setCpuInfo(ServerInfoVO serverInfo, CentralProcessor processor) {
        ServerInfoVO.CpuInfo cpuInfo = new ServerInfoVO.CpuInfo();
        cpuInfo.setCpuNum(processor.getLogicalProcessorCount());

        long[] prevTicks = processor.getSystemCpuLoadTicks();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
        long[] ticks = processor.getSystemCpuLoadTicks();

        long user = ticks[CentralProcessor.TickType.USER.getIndex()] - prevTicks[CentralProcessor.TickType.USER.getIndex()];
        long nice = ticks[CentralProcessor.TickType.NICE.getIndex()] - prevTicks[CentralProcessor.TickType.NICE.getIndex()];
        long sys = ticks[CentralProcessor.TickType.SYSTEM.getIndex()] - prevTicks[CentralProcessor.TickType.SYSTEM.getIndex()];
        long idle = ticks[CentralProcessor.TickType.IDLE.getIndex()] - prevTicks[CentralProcessor.TickType.IDLE.getIndex()];
        long iowait = ticks[CentralProcessor.TickType.IOWAIT.getIndex()] - prevTicks[CentralProcessor.TickType.IOWAIT.getIndex()];
        long irq = ticks[CentralProcessor.TickType.IRQ.getIndex()] - prevTicks[CentralProcessor.TickType.IRQ.getIndex()];
        long softirq = ticks[CentralProcessor.TickType.SOFTIRQ.getIndex()] - prevTicks[CentralProcessor.TickType.SOFTIRQ.getIndex()];
        long steal = ticks[CentralProcessor.TickType.STEAL.getIndex()] - prevTicks[CentralProcessor.TickType.STEAL.getIndex()];
        long totalCpu = user + nice + sys + idle + iowait + irq + softirq + steal;

        cpuInfo.setUsed(totalCpu > 0 ? Math.round((totalCpu - idle) * 10000.0 / totalCpu) / 100.0 : 0);
        cpuInfo.setFree(totalCpu > 0 ? Math.round(idle * 10000.0 / totalCpu) / 100.0 : 0);
        serverInfo.setCpu(cpuInfo);
    }

    private void setMemInfo(ServerInfoVO serverInfo, GlobalMemory memory) {
        ServerInfoVO.MemInfo memInfo = new ServerInfoVO.MemInfo();
        long totalMemory = memory.getTotal();
        long availableMemory = memory.getAvailable();
        long usedMemory = totalMemory - availableMemory;

        memInfo.setTotal(Math.round(totalMemory / (1024.0 * 1024 * 1024) * 100.0) / 100.0);
        memInfo.setUsed(Math.round(usedMemory / (1024.0 * 1024 * 1024) * 100.0) / 100.0);
        memInfo.setFree(Math.round(availableMemory / (1024.0 * 1024 * 1024) * 100.0) / 100.0);
        memInfo.setUsage(totalMemory > 0 ? Math.round(usedMemory * 10000.0 / totalMemory) / 100.0 : 0);
        serverInfo.setMem(memInfo);
    }

    private void setJvmInfo(ServerInfoVO serverInfo) {
        ServerInfoVO.JvmInfo jvmInfo = new ServerInfoVO.JvmInfo();
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory();
        long totalMemory = runtime.totalMemory();
        long freeMemory = runtime.freeMemory();
        long usedMemory = totalMemory - freeMemory;

        jvmInfo.setMax(Math.round(maxMemory / (1024.0 * 1024) * 100.0) / 100.0);
        jvmInfo.setTotal(Math.round(totalMemory / (1024.0 * 1024) * 100.0) / 100.0);
        jvmInfo.setUsed(Math.round(usedMemory / (1024.0 * 1024) * 100.0) / 100.0);
        jvmInfo.setFree(Math.round(freeMemory / (1024.0 * 1024) * 100.0) / 100.0);
        jvmInfo.setUsage(totalMemory > 0 ? Math.round(usedMemory * 10000.0 / totalMemory) / 100.0 : 0);
        jvmInfo.setJavaVersion(System.getProperty("java.version"));

        RuntimeMXBean runtimeMXBean = ManagementFactory.getRuntimeMXBean();
        long startTime = runtimeMXBean.getStartTime();
        jvmInfo.setStartTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault())
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        Duration duration = Duration.ofMillis(System.currentTimeMillis() - startTime);
        jvmInfo.setRunTime(duration.toDays() + "天" + duration.toHoursPart() + "小时" + duration.toMinutesPart() + "分钟");
        serverInfo.setJvm(jvmInfo);
    }

    private void setSysInfo(ServerInfoVO serverInfo) {
        ServerInfoVO.SysInfo sysInfo = new ServerInfoVO.SysInfo();
        sysInfo.setOsName(System.getProperty("os.name"));
        sysInfo.setOsArch(System.getProperty("os.arch"));
        sysInfo.setUserDir(System.getProperty("user.dir"));
        try {
            InetAddress addr = InetAddress.getLocalHost();
            sysInfo.setComputerName(addr.getHostName());
            sysInfo.setComputerIp(addr.getHostAddress());
        } catch (Exception ignored) {
        }
        serverInfo.setSys(sysInfo);
    }
}
