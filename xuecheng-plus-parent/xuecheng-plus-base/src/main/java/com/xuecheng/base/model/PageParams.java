package com.xuecheng.base.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 分页查询-分页参数
 */
@Data
public class PageParams {

    // 当前页码
    @Schema(description = "当前页码")
    private Long pageNo = 1L;

    // 每页显示记录数
    @Schema(description = "每页记录数")
    private Long pageSize = 30L;
}
