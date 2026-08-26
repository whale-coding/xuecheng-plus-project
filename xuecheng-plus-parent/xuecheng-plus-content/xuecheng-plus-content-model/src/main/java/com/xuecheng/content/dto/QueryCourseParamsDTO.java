package com.xuecheng.content.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 课程查询条件模型类
 */
@Data
public class QueryCourseParamsDTO {
    // 审核状态
    @Schema(description = "审核状态")
    private String auditStatus;

    // 课程名称
    @Schema(description = "课程名称")
    private String courseName;

    // 发布状态
    @Schema(description = "发布状态")
    private String publishStatus;
}
