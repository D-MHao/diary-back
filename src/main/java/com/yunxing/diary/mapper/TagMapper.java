package com.yunxing.diary.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yunxing.diary.entity.Tag;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;


@Mapper
public interface TagMapper extends BaseMapper<Tag> {

    @Select("select tag_name from article_tag where article_id = #{id}")
    public List<String> getTagByArticleId(int id);
}
