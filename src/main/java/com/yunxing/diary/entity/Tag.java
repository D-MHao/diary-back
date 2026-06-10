package com.yunxing.diary.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("article_tag")
public class Tag {

    @TableId(type = IdType.AUTO)
    private int tagId;

    private int articleId;
    @TableField("tag_name")
    private String name;


}
