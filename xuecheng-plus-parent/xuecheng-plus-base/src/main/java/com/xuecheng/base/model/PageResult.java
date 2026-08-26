package com.xuecheng.base.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * 分页查询结果模型类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResult<T> implements Serializable {

    // 数据列表
    @Schema(description = "数据列表")
    private List<T> items;

    // 总记录数
    @Schema(description = "总记录数")
    private Long counts;

    // 当前页码
    @Schema(description = "当前页码")
    private Long page;

    // 每页记录数
    @Schema(description = "每页记录数")
    private Long pageSize;
}
