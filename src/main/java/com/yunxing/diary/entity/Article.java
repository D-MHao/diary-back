package com.yunxing.diary.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
@TableName("article")
public class Article {

    @TableId(type = IdType.AUTO)
    private Integer articleId;

    private String title;

    @TableField(value = "create_date", fill = FieldFill.INSERT)
    private LocalDateTime createDate;

    @TableField(value = "update_date", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateDate;

    private String category;

    private String excerpt;

    private String content;

    @TableField("view_count")
    private Integer viewCount;

    private Integer status;

    /**
     * 标签列表（非数据库字段，用于前端展示）
     * 该属性并不总是有值，需通过联表查询或额外 SQL 填充
     */
    @TableField(exist = false)
    private List<String> tags;
}