package com.quickboot.monitor.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 服务器监控信息
 */
@Data
@Schema(description = "服务器监控信息")
public class ServerInfoVO {

    @Schema(description = "CPU信息")
    private CpuInfo cpu;

    @Schema(description = "内存信息")
    private MemInfo mem;

    @Schema(description = "JVM信息")
    private JvmInfo jvm;

    @Schema(description = "系统信息")
    private SysInfo sys;

    @Data
    @Schema(description = "CPU信息")
    public static class CpuInfo {
        @Schema(description = "CPU核心数")
        private int cpuNum;
        @Schema(description = "CPU使用率(%)")
        private double used;
        @Schema(description = "CPU空闲率(%)")
        private double free;
    }

    @Data
    @Schema(description = "内存信息")
    public static class MemInfo {
        @Schema(description = "总内存(GB)")
        private double total;
        @Schema(description = "已用内存(GB)")
        private double used;
        @Schema(description = "剩余内存(GB)")
        private double free;
        @Schema(description = "使用率(%)")
        private double usage;
    }

    @Data
    @Schema(description = "JVM信息")
    public static class JvmInfo {
        @Schema(description = "JVM最大内存(MB)")
        private double max;
        @Schema(description = "JVM总内存(MB)")
        private double total;
        @Schema(description = "JVM已用内存(MB)")
        private double used;
        @Schema(description = "JVM剩余内存(MB)")
        private double free;
        @Schema(description = "JVM使用率(%)")
        private double usage;
        @Schema(description = "Java版本")
        private String javaVersion;
        @Schema(description = "JVM启动时间")
        private String startTime;
        @Schema(description = "JVM运行时长")
        private String runTime;
    }

    @Data
    @Schema(description = "系统信息")
    public static class SysInfo {
        @Schema(description = "操作系统名称")
        private String osName;
        @Schema(description = "系统架构")
        private String osArch;
        @Schema(description = "主机名")
        private String computerName;
        @Schema(description = "主机IP")
        private String computerIp;
        @Schema(description = "项目路径")
        private String userDir;
    }
}
