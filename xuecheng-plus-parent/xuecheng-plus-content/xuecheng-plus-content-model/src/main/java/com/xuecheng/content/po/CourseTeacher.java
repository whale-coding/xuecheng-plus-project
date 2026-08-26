package com.xuecheng.content.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 课程-教师关系表
 */
@Data
@TableName("course_teacher")
@Schema(description = "课程-教师关系表")
public class CourseTeacher implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @Schema(description = "主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 课程标识
     */
    @Schema(description = "课程标识")
    private Long courseId;

    /**
     * 教师标识
     */
    @Schema(description = "教师标识")
    private String teacherName;

    /**
     * 教师职位
     */
    @Schema(description = "教师职位")
    private String position;

    /**
     * 教师简介
     */
    @Schema(description = "教师简介")
    private String introduction;

    /**
     * 照片
     */
    @Schema(description = "照片")
    private String photograph;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createDate;
}
