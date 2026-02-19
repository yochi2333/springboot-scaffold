package com.quickboot.gen.util;

import com.quickboot.gen.domain.GenConfig;
import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.Velocity;

import java.io.StringWriter;
import java.util.*;

/**
 * Velocity模板工具类
 */
public class VelocityUtils {

    private VelocityUtils() {
    }

    /** 模板文件列表 */
    private static final List<String[]> TEMPLATES = Arrays.asList(
            new String[]{"vm/java/entity.java.vm", "entity", ".java"},
            new String[]{"vm/java/mapper.java.vm", "mapper", "Mapper.java"},
            new String[]{"vm/java/service.java.vm", "service", "Service.java"},
            new String[]{"vm/java/serviceImpl.java.vm", "service/impl", "ServiceImpl.java"},
            new String[]{"vm/java/controller.java.vm", "controller", "Controller.java"},
            new String[]{"vm/java/dto.java.vm", "dto", "DTO.java"},
            new String[]{"vm/java/vo.java.vm", "vo", "VO.java"},
            new String[]{"vm/java/convert.java.vm", "convert", "Convert.java"},
            new String[]{"vm/xml/mapper.xml.vm", "mapper/xml", "Mapper.xml"}
    );

    /**
     * 初始化Velocity
     */
    public static void initVelocity() {
        Properties props = new Properties();
        props.setProperty("resource.loaders", "class");
        props.setProperty("resource.loader.class.class",
                "org.apache.velocity.runtime.resource.loader.ClasspathResourceLoader");
        props.setProperty("input.encoding", "UTF-8");
        props.setProperty("output.encoding", "UTF-8");
        Velocity.init(props);
    }

    /**
     * 准备Velocity上下文
     */
    public static VelocityContext prepareContext(GenConfig config) {
        VelocityContext context = new VelocityContext();
        context.put("packageName", config.getPackageName());
        context.put("moduleName", config.getModuleName());
        context.put("author", config.getAuthor());
        context.put("tableName", config.getTableName());
        context.put("tableComment", config.getTableComment());
        context.put("className", config.getClassName());
        context.put("classNameLower", config.getClassNameLower());
        context.put("columns", config.getColumns());
        context.put("pkColumn", config.getPkColumn());
        context.put("importTypes", GenUtils.getImportTypes(config.getColumns()));
        return context;
    }

    /**
     * 渲染所有模板
     * @return Map<文件路径, 文件内容>
     */
    public static Map<String, String> renderTemplates(GenConfig config) {
        initVelocity();
        VelocityContext context = prepareContext(config);
        Map<String, String> results = new LinkedHashMap<>();

        for (String[] tmpl : TEMPLATES) {
            String templatePath = tmpl[0];
            String subPackage = tmpl[1];
            String fileSuffix = tmpl[2];

            StringWriter sw = new StringWriter();
            Template template = Velocity.getTemplate("templates/" + templatePath, "UTF-8");
            template.merge(context, sw);

            String fileName;
            String filePath;
            if (templatePath.endsWith(".xml.vm")) {
                fileName = config.getClassName() + fileSuffix;
                filePath = "mapper/xml/" + fileName;
            } else if ("entity".equals(subPackage)) {
                fileName = config.getClassName() + fileSuffix;
                filePath = config.getPackageName().replace(".", "/") + "/entity/" + fileName;
            } else {
                fileName = config.getClassName() + fileSuffix;
                filePath = config.getPackageName().replace(".", "/") + "/" + subPackage + "/" + fileName;
            }

            results.put(filePath, sw.toString());
        }

        return results;
    }

    /**
     * 获取模板列表
     */
    public static List<String[]> getTemplates() {
        return TEMPLATES;
    }
}
